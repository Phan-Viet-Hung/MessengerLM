package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryIteratorException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SetupSummary {
    private SetupSummary() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v14 */
    static String build(Context context, SettingsText settingsText) throws PackageManager.NameNotFoundException {
        ?? r3 = 0;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        boolean z = Settings.preferences.getBoolean("paused", false);
        boolean zIsSafeMode = CrashGuard.isSafeMode();
        StringBuilder sbAppend = new StringBuilder("MessengerLM v").append("v0.31.0").append("\nHost package: ").append(context.getPackageName()).append("\nSettings provider: ").append(HostScreens.settingsProviderFound(context) ? "found" : "missing").append("\nHost version: ").append(packageInfo.versionName == null ? "unknown" : packageInfo.versionName).append("\nHost version code: ").append(packageInfo.getLongVersionCode()).append("\nPatched from: ").append(ProblemReport.patchedFrom(HostScreens.originalBuild(), Settings.preview)).append("\nBundle: ").append(ProblemReport.bundle("")).append("\nAndroid API: ").append(Build.VERSION.SDK_INT).append("\nPaused: ").append(z).append("\nSafe mode: ").append(zIsSafeMode).append('\n');
        if (Settings.preview) {
            sbAppend.append("Mode: UI preview. Does not change Messenger.\n");
        }
        sbAppend.append(settingsText.get("setup_activity_help", new Object[0])).append("\nControls:\n");
        String[][] strArr = SettingsActivity.CONTROLS;
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String[] strArr2 = strArr[i];
            String str = strArr2[r3];
            boolean zContains = Settings.installed.contains(str);
            boolean z2 = Settings.preferences.getBoolean(str, r3);
            long jLastActive = Settings.lastActive(str);
            Boolean boolHeldUntilRestart = Settings.heldUntilRestart(str);
            sbAppend.append(str).append(": installed=").append(zContains).append(", selected=").append(z2).append(", active=").append(!Settings.preview && zContains && z2 && !z && !zIsSafeMode && Settings.available(str)).append(", last_active=").append(jLastActive == 0 ? "none" : ((System.currentTimeMillis() - jLastActive) / 1000) + "s ago").append(boolHeldUntilRestart == null ? "" : ", until_restart=" + String.valueOf(boolHeldUntilRestart)).append(", scope=").append(settingsText.control(strArr2, 2)).append('\n');
            i++;
            r3 = 0;
        }
        String str2 = HostScreens.lateStart;
        StringBuilder sbAppend2 = sbAppend.append("Late start: ");
        if (str2 == null) {
            str2 = "not needed";
        }
        sbAppend2.append(str2).append('\n');
        long[] jArrFind = MountedBuild.find(context);
        sbAppend.append("Mounted build: ").append(jArrFind == null ? "matches" : "installed " + jArrFind[r3] + ", patched from " + jArrFind[1]).append('\n');
        String str3 = context.getApplicationInfo().dataDir;
        sbAppend.append("Analytics stores: ").append(str3 == null ? "unreadable" : analyticsStores(new File(str3))).append('\n');
        sbAppend.append("Facebook caller checks: ").append(MessengerSignature.callerSummary()).append('\n');
        sbAppend.append("Push: ").append(GmsCore.pushRoute(context)).append('\n');
        Map<String, String> mapLastHookErrors = Settings.lastHookErrors();
        if (!mapLastHookErrors.isEmpty()) {
            sbAppend.append("Hook errors:\n");
        }
        for (Map.Entry<String, String> entry : mapLastHookErrors.entrySet()) {
            String value = entry.getValue();
            int iLastIndexOf = value.lastIndexOf(124);
            sbAppend.append(entry.getKey()).append(": ").append(iLastIndexOf < 0 ? value : value.substring(r3, iLastIndexOf)).append(", ").append(Instant.ofEpochMilli(Settings.hookErrorTime(value)).truncatedTo(ChronoUnit.SECONDS)).append('\n');
        }
        return sbAppend.toString();
    }

    static String analyticsStores(File file) {
        return analyticsStores(file, 20000, 2000);
    }

    static String analyticsStores(File file, int i, int i2) throws Throwable {
        int[] iArr = {i, i2};
        List<Path> listFolders = folders(file.toPath(), iArr, false);
        if (listFolders == null) {
            return "unreadable";
        }
        TreeMap treeMap = new TreeMap();
        for (Path path : listFolders) {
            if (namesAnalytics(path)) {
                treeMap.put(path.getFileName().toString(), path);
            } else {
                List<Path> listFolders2 = folders(path, iArr, true);
                if (listFolders2 != null) {
                    for (Path path2 : listFolders2) {
                        treeMap.put(String.valueOf(path.getFileName()) + "/" + String.valueOf(path2.getFileName()), path2);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            arrayList.add(storeSize((String) entry.getKey(), (Path) entry.getValue(), iArr));
        }
        return arrayList.isEmpty() ? "none" : String.join(", ", arrayList);
    }

    private static boolean namesAnalytics(Path path) {
        return path.getFileName().toString().toLowerCase(Locale.ROOT).contains("analytics");
    }

    private static List<Path> folders(Path path, int[] iArr, boolean z) throws Throwable {
        Throwable th;
        ArrayList arrayList = new ArrayList();
        int i = iArr[1];
        iArr[1] = i - 1;
        if (i <= 0) {
            return arrayList;
        }
        try {
            DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            try {
                for (Path path2 : directoryStreamNewDirectoryStream) {
                    int i2 = iArr[0];
                    iArr[0] = i2 - 1;
                    if (i2 <= 0) {
                        break;
                    }
                    if (!z || namesAnalytics(path2)) {
                        if (Files.isDirectory(path2, LinkOption.NOFOLLOW_LINKS)) {
                            arrayList.add(path2);
                        }
                    }
                }
                if (directoryStreamNewDirectoryStream != null) {
                    directoryStreamNewDirectoryStream.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable th3) {
                        th = th3;
                        if (th == null) {
                            throw th;
                        }
                        if (th != th) {
                            try {
                                th.addSuppressed(th);
                            } catch (IOException | SecurityException | DirectoryIteratorException e) {
                                return null;
                            }
                        }
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static String storeSize(String str, Path path, int[] iArr) throws Throwable {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(path);
        long j = 0;
        long size = 0;
        boolean z = false;
        while (!arrayDeque.isEmpty()) {
            int i = iArr[1];
            iArr[1] = i - 1;
            if (i <= 0) {
                z = true;
                break;
            }
            Throwable th = null;
            try {
                DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream((Path) arrayDeque.poll());
                try {
                    for (Path path2 : directoryStreamNewDirectoryStream) {
                        int i2 = iArr[0];
                        iArr[0] = i2 - 1;
                        if (i2 <= 0) {
                            if (directoryStreamNewDirectoryStream != null) {
                                try {
                                    directoryStreamNewDirectoryStream.close();
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = true;
                                    if (th != null) {
                                        if (th != th) {
                                            try {
                                                th.addSuppressed(th);
                                            } catch (IOException e) {
                                            } catch (SecurityException e2) {
                                            } catch (DirectoryIteratorException e3) {
                                            }
                                        }
                                        th = th;
                                    }
                                    throw th;
                                }
                            }
                            z = true;
                            break;
                        }
                        try {
                            BasicFileAttributes attributes = Files.readAttributes(path2, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                            if (attributes.isDirectory()) {
                                arrayDeque.add(path2);
                            } else if (attributes.isRegularFile()) {
                                j++;
                                size += attributes.size();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            if (directoryStreamNewDirectoryStream != null) {
                                try {
                                    directoryStreamNewDirectoryStream.close();
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (th != null) {
                                        if (th != th) {
                                            th.addSuppressed(th);
                                        }
                                        th = th;
                                    }
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    }
                    if (directoryStreamNewDirectoryStream != null) {
                        directoryStreamNewDirectoryStream.close();
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
        String str2 = z ? "+" : "";
        return str + " " + j + str2 + " files " + size + str2 + " bytes";
    }
}
