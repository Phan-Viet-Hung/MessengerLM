package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * MessengerLM Studio Info-page error log.
 *
 * <p>New Studio sections normally swallow {@link Throwable} so they cannot break
 * Messenger. This class records those swallowed failures, system crashes and
 * manual test entries to {@code files/messengerlm-errors.log}, mirrors them to
 * {@code adb logcat}, and provides native Info-section buttons to view, copy,
 * share or clear the log for sending to development.
 *
 * <p>Secrets are redacted best-effort. Review before sending; logcat/screenshots
 * can still contain private data.
 */
public final class ErrorLog {
    public static final String LOGCAT_TAG = "MessengerLM";
    public static final String FILE_NAME = "messengerlm-errors.log";
    public static final int MAX_LOG_CHARS = 256 * 1024;

    private static volatile Context app;
    private static volatile boolean handlerInstalled;
    private static volatile Thread.UncaughtExceptionHandler previousHandler;

    private ErrorLog() {
    }

    /** Called from ChatVault.init / SettingsActivity; safe to call repeatedly. */
    public static void attach(Context context) {
        if (context == null) {
            return;
        }
        try {
            app = context.getApplicationContext();
            if (app == null) {
                app = context;
            }
            installUncaughtHandler();
        } catch (Throwable ignored) {
        }
    }

    public static void init(Application application) {
        attach(application);
    }

    private static synchronized void installUncaughtHandler() {
        if (handlerInstalled) {
            return;
        }
        try {
            previousHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
                @Override
                public void uncaughtException(Thread thread, Throwable throwable) {
                    record("UncaughtException", throwable);
                    if (previousHandler != null) {
                        previousHandler.uncaughtException(thread, throwable);
                    } else {
                        System.exit(10);
                    }
                }
            });
            handlerInstalled = true;
        } catch (Throwable ignored) {
        }
    }

    /** Record a swallowed or shown error. Never throws. */
    public static void record(String tag, Throwable throwable) {
        record((Context) null, tag, throwable);
    }

    public static void record(Context context, String tag, Throwable throwable) {
        if (throwable == null) {
            return;
        }
        try {
            String message = tag == null ? "error" : tag;
            String trace = stackTrace(throwable);
            writeLine(context, message, trace);
            try {
                Log.e(LOGCAT_TAG, message + ": " + redact(throwable.toString()), throwable);
            } catch (Throwable ignored) {
            }
        } catch (Throwable ignored) {
        }
    }

    public static void record(String tag, String message) {
        record((Context) null, tag, message);
    }

    public static void record(Context context, String tag, String message) {
        try {
            writeLine(context, tag == null ? "message" : tag, redact(message == null ? "" : message));
            try {
                Log.e(LOGCAT_TAG, (tag == null ? "message" : tag) + ": " + redact(message == null ? "" : message));
            } catch (Throwable ignored) {
            }
        } catch (Throwable ignored) {
        }
    }


    private static void writeLine(Context context, String tag, String body) {
        Context target = context != null ? context.getApplicationContext() : app;
        if (target == null) {
            target = app;
        }
        String timestamp;
        try {
            timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS Z", Locale.US).format(new Date());
        } catch (Throwable ignored) {
            timestamp = String.valueOf(System.currentTimeMillis());
        }
        StringBuilder out = new StringBuilder();
        out.append("---- ").append(timestamp).append(' ').append(redact(tag)).append(" ----\n");
        out.append(redact(body)).append('\n');

        try {
            if (target != null) {
                File file = logFile(target);
                synchronized (ErrorLog.class) {
                    trim(file);
                    FileOutputStream stream = new FileOutputStream(file, true);
                    try {
                        stream.write(out.toString().getBytes(StandardCharsets.UTF_8));
                        stream.flush();
                    } finally {
                        stream.close();
                    }
                    trim(file);
                }
            }
        } catch (Throwable ignored) {
            // Logcat still receives the error; never recurse.
        }
    }

    private static void trim(File file) {
        try {
            if (!file.isFile() || file.length() <= MAX_LOG_CHARS) {
                return;
            }
            byte[] all = readBytes(file);
            int keepFrom = Math.max(0, all.length - MAX_LOG_CHARS / 2);
            // Preserve UTF-8 boundary crudely; logs are best-effort.
            while (keepFrom < all.length && (all[keepFrom] & 0xC0) == 0x80) {
                keepFrom++;
            }
            FileOutputStream out = new FileOutputStream(file, false);
            try {
                out.write("---- log trimmed ----\n".getBytes(StandardCharsets.UTF_8));
                out.write(all, keepFrom, all.length - keepFrom);
                out.flush();
            } finally {
                out.close();
            }
        } catch (Throwable ignored) {
        }
    }

    private static byte[] readBytes(File file) {
        try {
            java.io.FileInputStream in = new java.io.FileInputStream(file);
            try {
                java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream((int) file.length());
                byte[] buffer = new byte[8192];
                int n;
                while ((n = in.read(buffer)) > 0) {
                    out.write(buffer, 0, n);
                }
                return out.toByteArray();
            } finally {
                in.close();
            }
        } catch (Throwable ignored) {
            return new byte[0];
        }
    }

    private static String stackTrace(Throwable throwable) {
        try {
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            throwable.printStackTrace(pw);
            pw.flush();
            return sw.toString();
        } catch (Throwable ignored) {
            return String.valueOf(throwable);
        }
    }

    /** Best-effort redaction for obvious secrets. Review logs before sharing. */
    public static String redact(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        String safe = text;
        try {
            safe = safe.replaceAll("(?i)(password|passwd|pass|token|oauth|api_key|apikey|secret|keystore|ks-pass|key-pass|private_key)([\"'=: ]+)([^\\s\"',;]+)",
                    "$1$2<redacted>");
            safe = safe.replaceAll("(?i)(password|passwd|pass|token|oauth|api_key|apikey|secret|keystore|ks-pass|key-pass|private_key)([=:])([^&\\s]+)",
                    "$1$2<redacted>");
            safe = safe.replaceAll("gho_[A-Za-z0-9_]+", "gho_<redacted>");
            safe = safe.replaceAll("ghp_[A-Za-z0-9_]+", "ghp_<redacted>");
            safe = safe.replaceAll("github_pat_[A-Za-z0-9_]+", "github_pat_<redacted>");
        } catch (Throwable ignored) {
        }
        return safe;
    }

    public static File logFile(Context context) {
        Context target = context != null ? context.getApplicationContext() : app;
        if (target == null) {
            return new File(FILE_NAME);
        }
        return new File(target.getFilesDir(), FILE_NAME);
    }

    /** Current log plus device/package diagnostics, no secrets. */
    public static String readLog(Context context) {
        try {
            File file = logFile(context);
            if (!file.isFile() || file.length() <= 0) {
                return "";
            }
            byte[] bytes = readBytes(file);
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Throwable ignored) {
            return "";
        }
    }

    public static String diagnostics(Context context) {
        StringBuilder out = new StringBuilder();
        out.append("MessengerLM error log\n");
        out.append("package=").append(context != null ? context.getPackageName() : "unknown").append('\n');
        out.append("android=").append(Build.VERSION.RELEASE).append(" sdk=").append(Build.VERSION.SDK_INT).append('\n');
        out.append("manufacturer=").append(Build.MANUFACTURER).append('\n');
        out.append("model=").append(Build.MODEL).append('\n');
        if (context != null) {
            try {
                PackageManager pm = context.getPackageManager();
                PackageInfo info = pm.getPackageInfo(context.getPackageName(), 0);
                out.append("versionName=").append(info.versionName).append('\n');
                out.append("versionCode=").append(info.versionCode).append('\n');
            } catch (Throwable ignored) {
            }
        }
        out.append("logFile=").append(logFile(context).getAbsolutePath()).append('\n');
        out.append("\n").append(readLog(context));
        return redact(out.toString());
    }

    public static void clear(Context context) {
        try {
            File file = logFile(context);
            if (file.isFile() && !file.delete()) {
                FileOutputStream out = new FileOutputStream(file, false);
                out.close();
            }
        } catch (Throwable ignored) {
        }
    }

    public static void copy(Context context, String text) {
        try {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                clipboard.setPrimaryClip(ClipData.newPlainText("MessengerLM error log", text == null ? "" : text));
                Toast.makeText(context, "Log copied", Toast.LENGTH_SHORT).show();
            }
        } catch (Throwable ignored) {
        }
    }

    public static void share(Activity activity, String text) {
        try {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "MessengerLM error log");
            send.putExtra(Intent.EXTRA_TEXT, text == null ? "" : text);
            activity.startActivity(Intent.createChooser(send, "Share error log"));
        } catch (Throwable ignored) {
        }
    }

    /** Native MessengerLM Studio section for the `app` / Info page. */
    public static void addSection(SettingsActivity activity, LinearLayout parent) {
        if (activity == null || parent == null) {
            return;
        }
        try {
            attach(activity);
            final SettingsUi ui = activity.ui;
            final boolean vietnamese = activity.text != null && activity.text.isVietnamese();

            final LinearLayout section = ui.panel();
            section.setClipChildren(false);
            ui.add(section, ui.text(vietnamese ? "Nhật ký lỗi" : "Error log", 17, ui.text, true), 0);
            ui.add(section, ui.text(vietnamese
                            ? "Lưu lỗi trong app + logcat `MessengerLM`. Gửi nội dung đã che token."
                            : "Stores app errors + `MessengerLM` logcat. Share redacted text for debugging.",
                    12, ui.muted, false), 3);

            final TextView path = ui.text(logFile(activity).getAbsolutePath(), 11, ui.muted, false);
            ui.add(section, path, 6);

            final LinearLayout buttons = ui.row();
            final Button show = ui.button(vietnamese ? "Xem log" : "View log");
            final Button copy = ui.button(vietnamese ? "Copy" : "Copy");
            final Button share = ui.button(vietnamese ? "Gửi" : "Share");
            final Button clear = ui.button(vietnamese ? "Xóa" : "Clear");
            buttons.addView(show, rowParams(ui));
            buttons.addView(copy, rowParams(ui));
            buttons.addView(share, rowParams(ui));
            buttons.addView(clear, rowParams(ui));
            ui.add(section, buttons, 8);

            final ScrollView scroller = new ScrollView(activity);
            scroller.setFillViewport(true);
            final TextView text = ui.text(vietnamese ? "Chưa có lỗi." : "No errors recorded.", 11, ui.text, false);
            text.setTextIsSelectable(true);
            text.setTypeface(android.graphics.Typeface.MONOSPACE);
            text.setTextSize(11);
            scroller.addView(text, new ScrollView.LayoutParams(-1, -2));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, ui.dp(220));
            params.topMargin = ui.dp(8);
            section.addView(scroller, params);

            final Button test = ui.button(vietnamese ? "Ghi thử" : "Record test entry");
            ui.add(section, test, 8);
            ui.add(parent, section, 14);

            Runnable refresh = new Runnable() {
                @Override
                public void run() {
                    String log = readLog(activity);
                    text.setText(log.isEmpty() ? (vietnamese ? "Chưa có lỗi." : "No errors recorded.") : log);
                    path.setText(logFile(activity).getAbsolutePath());
                    scroller.post(new Runnable() {
                        @Override
                        public void run() {
                            scroller.fullScroll(View.FOCUS_DOWN);
                        }
                    });
                }
            };

            show.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    refresh.run();
                }
            });
            copy.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    copy(activity, diagnostics(activity));
                }
            });
            share.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    share(activity, diagnostics(activity));
                }
            });
            clear.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clear(activity);
                    text.setText(vietnamese ? "Chưa có lỗi." : "No errors recorded.");
                }
            });
            test.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    record(activity, "ManualTest", "Manual error-log test from MessengerLM Studio Info");
                    refresh.run();
                }
            });

            refresh.run();
        } catch (Throwable ignored) {
            // Never break Studio Info.
        }
    }

    private static LinearLayout.LayoutParams rowParams(SettingsUi ui) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -2, 1.0f);
        params.leftMargin = ui.dp(3);
        params.rightMargin = ui.dp(3);
        return params;
    }
}
