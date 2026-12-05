package app.hushmessenger.extension;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class GalleryActivity extends Activity {
    private static final int PICK = 1;
    static final long RESULT_TIMEOUT_MILLIS = 30000;
    private ResultJob job;
    private boolean retained;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    static Executor work = new ThreadPoolExecutor(1, 1, 10, TimeUnit.SECONDS, new ArrayBlockingQueue(1), new ThreadFactory() { // from class: app.hushmessenger.extension.GalleryActivity$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return GalleryActivity.lambda$0(runnable);
        }
    });

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMGalleryResult");
        thread.setDaemon(true);
        return thread;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.onCreate(bundle);
        Object lastNonConfigurationInstance = getLastNonConfigurationInstance();
        if (lastNonConfigurationInstance instanceof ResultJob) {
            this.job = (ResultJob) lastNonConfigurationInstance;
            this.job.attach(this);
            return;
        }
        if (bundle != null && bundle.getBoolean("reading")) {
            give("gallery_failed", GalleryPicker.Outcome.RESULT_INVALID);
            return;
        }
        if (bundle != null) {
            return;
        }
        try {
            Intent intentPickIntent = GalleryPicker.pickIntent(this);
            if (intentPickIntent == null) {
                give("gallery_missing", GalleryPicker.Outcome.PICKER_MISSING);
            } else {
                startActivityForResult(intentPickIntent, 1);
            }
        } catch (ActivityNotFoundException e) {
            give("gallery_missing", GalleryPicker.Outcome.PICKER_MISSING);
        } catch (RuntimeException e2) {
            Settings.hookFailedPrivately("external_gallery", "Can't open your gallery app", e2);
            give("gallery_failed", GalleryPicker.Outcome.LAUNCH_FAILED);
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1 || this.job != null || isFinishing()) {
            return;
        }
        if (i2 != -1) {
            complete(null, GalleryPicker.Outcome.CANCELED);
            return;
        }
        this.job = new ResultJob(getApplicationContext(), intent);
        this.job.attach(this);
        this.job.start();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("reading", this.job != null);
    }

    @Override // android.app.Activity
    public Object onRetainNonConfigurationInstance() {
        this.retained = true;
        if (this.job != null) {
            this.job.owner.clear();
        }
        return this.job;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (this.job != null) {
            if (this.job.owner.get() == this) {
                this.job.owner.clear();
            }
            if (!this.retained && !isChangingConfigurations()) {
                this.job.cancel();
            }
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void complete(Intent intent, GalleryPicker.Outcome outcome) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        GalleryPicker.lastOutcome = outcome;
        if (intent == null && outcome != GalleryPicker.Outcome.CANCELED) {
            Toast.makeText(this, new SettingsText(this).get("gallery_failed", new Object[0]), 1).show();
        }
        if (intent != null) {
            setResult(-1, intent);
        } else {
            setResult(0);
        }
        finish();
    }

    private void give(String str, GalleryPicker.Outcome outcome) {
        GalleryPicker.lastOutcome = outcome;
        Toast.makeText(this, new SettingsText(this).get(str, new Object[0]), 1).show();
        setResult(0);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class ResultJob {
        private boolean canceled;
        private final Context context;
        private Intent data;
        private boolean finished;
        private GalleryPicker.Outcome outcome;
        private Intent result;
        private FutureTask<Void> task;
        private WeakReference<GalleryActivity> owner = new WeakReference<>(null);
        private final Runnable timeout = new Runnable() { // from class: app.hushmessenger.extension.GalleryActivity$ResultJob$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m110lambda$0$apphushmessengerextensionGalleryActivity$ResultJob();
            }
        };

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-GalleryActivity$ResultJob, reason: not valid java name */
        /* synthetic */ void m110lambda$0$apphushmessengerextensionGalleryActivity$ResultJob() {
            m112lambda$2$apphushmessengerextensionGalleryActivity$ResultJob(null, GalleryPicker.Outcome.RESULT_TIMEOUT);
            if (this.task != null) {
                this.task.cancel(true);
            }
        }

        ResultJob(Context context, Intent intent) {
            this.context = context;
            this.data = intent;
        }

        void attach(GalleryActivity galleryActivity) {
            this.owner = new WeakReference<>(galleryActivity);
            if (!this.finished || this.canceled) {
                return;
            }
            galleryActivity.complete(this.result, this.outcome);
        }

        void start() {
            GalleryActivity.MAIN.postDelayed(this.timeout, GalleryActivity.RESULT_TIMEOUT_MILLIS);
            this.task = new FutureTask<>(new Callable() { // from class: app.hushmessenger.extension.GalleryActivity$ResultJob$$ExternalSyntheticLambda1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f$0.m111lambda$1$apphushmessengerextensionGalleryActivity$ResultJob();
                }
            });
            try {
                GalleryActivity.work.execute(this.task);
            } catch (RejectedExecutionException e) {
                m112lambda$2$apphushmessengerextensionGalleryActivity$ResultJob(null, GalleryPicker.Outcome.RESULT_BUSY);
            }
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-GalleryActivity$ResultJob, reason: not valid java name */
        /* synthetic */ Void m111lambda$1$apphushmessengerextensionGalleryActivity$ResultJob() throws Exception {
            final Intent intentHandBack;
            final GalleryPicker.Outcome outcome = GalleryPicker.Outcome.RESULT_INVALID;
            try {
                try {
                    intentHandBack = GalleryPicker.handBack(this.context, this.data);
                    if (intentHandBack != null) {
                        GalleryPicker.requireReadable(this.context, intentHandBack);
                        outcome = GalleryPicker.Outcome.SELECTED;
                    }
                    this.data = null;
                } catch (IOException e) {
                    this.data = null;
                    intentHandBack = null;
                } catch (SecurityException e2) {
                    outcome = GalleryPicker.Outcome.RESULT_REVOKED;
                    this.data = null;
                    intentHandBack = null;
                } catch (RuntimeException e3) {
                    this.data = null;
                    intentHandBack = null;
                }
                Runnable runnable = new Runnable() { // from class: app.hushmessenger.extension.GalleryActivity$ResultJob$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m112lambda$2$apphushmessengerextensionGalleryActivity$ResultJob(intentHandBack, outcome);
                    }
                };
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    runnable.run();
                } else {
                    GalleryActivity.MAIN.post(runnable);
                }
                return null;
            } catch (Throwable th) {
                this.data = null;
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: finish, reason: merged with bridge method [inline-methods] */
        public void m112lambda$2$apphushmessengerextensionGalleryActivity$ResultJob(Intent intent, GalleryPicker.Outcome outcome) {
            if (this.finished || this.canceled) {
                return;
            }
            this.finished = true;
            GalleryActivity.MAIN.removeCallbacks(this.timeout);
            this.data = null;
            this.result = intent;
            this.outcome = outcome;
            GalleryActivity galleryActivity = this.owner.get();
            if (galleryActivity != null) {
                galleryActivity.complete(this.result, this.outcome);
            }
        }

        void cancel() {
            this.canceled = true;
            GalleryActivity.MAIN.removeCallbacks(this.timeout);
            if (this.task != null) {
                this.task.cancel(true);
            }
            this.owner.clear();
            this.data = null;
            this.result = null;
        }
    }
}
