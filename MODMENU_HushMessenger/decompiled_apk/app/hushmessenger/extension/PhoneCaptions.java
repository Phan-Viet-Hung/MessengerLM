package app.hushmessenger.extension;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.icu.util.ULocale;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.speech.RecognitionListener;
import android.speech.RecognitionSupport;
import android.speech.RecognitionSupportCallback;
import android.speech.SpeechRecognizer;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructPollfd;
import android.view.translation.TranslationCapability;
import android.view.translation.TranslationContext;
import android.view.translation.TranslationManager;
import android.view.translation.TranslationRequest;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponse;
import android.view.translation.TranslationSpec;
import android.view.translation.Translator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class PhoneCaptions implements CallCaptions.Parts {
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final Executor ON_MAIN;
    private static final long TRANSLATOR_WAIT_MILLIS = 15000;

    PhoneCaptions() {
    }

    static {
        final Handler handler = MAIN;
        handler.getClass();
        ON_MAIN = new Executor() { // from class: app.hushmessenger.extension.PhoneCaptions$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    @Override // app.hushmessenger.extension.CallCaptions.Parts
    public CallCaptions.Listening listen(Context context, CallCaptions.Feed feed, String str) {
        if (!SpeechRecognizer.isOnDeviceRecognitionAvailable(context)) {
            CallCaptions.note("call_captions_no_recognizer");
            return null;
        }
        Captioner captioner = new Captioner(context, feed, str);
        captioner.start();
        return captioner;
    }

    @Override // app.hushmessenger.extension.CallCaptions.Parts
    public void translator(Context context, String str, String str2, final Consumer<CallCaptions.Translating> consumer) {
        TranslationManager translationManager = (TranslationManager) context.getSystemService(TranslationManager.class);
        if (translationManager == null) {
            consumer.accept(null);
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final Runnable runnable = new Runnable() { // from class: app.hushmessenger.extension.PhoneCaptions$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PhoneCaptions.lambda$1(atomicBoolean, consumer);
            }
        };
        MAIN.postDelayed(runnable, TRANSLATOR_WAIT_MILLIS);
        translationManager.createOnDeviceTranslator(new TranslationContext.Builder(spec(str), spec(str2)).build(), ON_MAIN, new Consumer() { // from class: app.hushmessenger.extension.PhoneCaptions$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PhoneCaptions.lambda$2(runnable, atomicBoolean, consumer, (Translator) obj);
            }
        });
    }

    static /* synthetic */ void lambda$1(AtomicBoolean atomicBoolean, Consumer consumer) {
        if (atomicBoolean.compareAndSet(false, true)) {
            consumer.accept(null);
        }
    }

    static /* synthetic */ void lambda$2(Runnable runnable, AtomicBoolean atomicBoolean, Consumer consumer, Translator translator) {
        MAIN.removeCallbacks(runnable);
        if (!atomicBoolean.compareAndSet(false, true)) {
            if (translator != null) {
                translator.destroy();
                return;
            }
            return;
        }
        consumer.accept(translator == null ? null : new Translation(translator));
    }

    @Override // app.hushmessenger.extension.CallCaptions.Parts
    public CallCaptions.Speaking voice(Context context, String str, boolean z) {
        return new Voice(context, str, z);
    }

    @Override // app.hushmessenger.extension.CallCaptions.Parts
    public void heardLanguages(Context context, final BiConsumer<List<String>, List<String>> biConsumer) {
        if (!SpeechRecognizer.isOnDeviceRecognitionAvailable(context)) {
            biConsumer.accept(null, null);
        } else {
            final SpeechRecognizer speechRecognizerCreateOnDeviceSpeechRecognizer = SpeechRecognizer.createOnDeviceSpeechRecognizer(context);
            speechRecognizerCreateOnDeviceSpeechRecognizer.checkRecognitionSupport(new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form"), ON_MAIN, new RecognitionSupportCallback() { // from class: app.hushmessenger.extension.PhoneCaptions.1
                @Override // android.speech.RecognitionSupportCallback
                public void onSupportResult(RecognitionSupport recognitionSupport) {
                    speechRecognizerCreateOnDeviceSpeechRecognizer.destroy();
                    ArrayList arrayList = new ArrayList(recognitionSupport.getSupportedOnDeviceLanguages());
                    for (String str : recognitionSupport.getPendingOnDeviceLanguages()) {
                        if (!arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                    arrayList.removeAll(recognitionSupport.getInstalledOnDeviceLanguages());
                    biConsumer.accept(new ArrayList(recognitionSupport.getInstalledOnDeviceLanguages()), arrayList);
                }

                @Override // android.speech.RecognitionSupportCallback
                public void onError(int i) {
                    speechRecognizerCreateOnDeviceSpeechRecognizer.destroy();
                    biConsumer.accept(null, null);
                }
            });
        }
    }

    @Override // app.hushmessenger.extension.CallCaptions.Parts
    public void shownLanguages(Context context, final String str, final Consumer<List<String>> consumer) {
        final TranslationManager translationManager = (TranslationManager) context.getSystemService(TranslationManager.class);
        if (translationManager == null) {
            consumer.accept(Collections.emptyList());
        } else {
            new Thread(new Runnable() { // from class: app.hushmessenger.extension.PhoneCaptions$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    PhoneCaptions.lambda$3(translationManager, str, consumer);
                }
            }, "MessengerLMCaptionLanguages").start();
        }
    }

    static /* synthetic */ void lambda$3(TranslationManager translationManager, String str, final Consumer consumer) throws PackageManager.NameNotFoundException {
        final ArrayList arrayList = new ArrayList();
        try {
            for (TranslationCapability translationCapability : translationManager.getOnDeviceTranslationCapabilities(1, 1)) {
                if (translationCapability.getState() != 4 && CallCaptions.sameLanguage(translationCapability.getSourceSpec().getLocale().toLanguageTag(), str)) {
                    String languageTag = translationCapability.getTargetSpec().getLocale().toLanguageTag();
                    if (arrayList.contains(languageTag)) {
                        continue;
                    } else {
                        arrayList.add(languageTag);
                    }
                }
            }
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately("call_captions", "Couldn't list the phone's translations", e);
        }
        MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.PhoneCaptions$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                consumer.accept(arrayList);
            }
        });
    }

    @Override // app.hushmessenger.extension.CallCaptions.Parts
    public void download(Context context, String str) {
        if (SpeechRecognizer.isOnDeviceRecognitionAvailable(context)) {
            final SpeechRecognizer speechRecognizerCreateOnDeviceSpeechRecognizer = SpeechRecognizer.createOnDeviceSpeechRecognizer(context);
            speechRecognizerCreateOnDeviceSpeechRecognizer.triggerModelDownload(recognizing(str));
            Handler handler = MAIN;
            speechRecognizerCreateOnDeviceSpeechRecognizer.getClass();
            handler.postDelayed(new Runnable() { // from class: app.hushmessenger.extension.PhoneCaptions$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    speechRecognizerCreateOnDeviceSpeechRecognizer.destroy();
                }
            }, 10000L);
        }
    }

    private static TranslationSpec spec(String str) {
        return new TranslationSpec(ULocale.forLanguageTag(str), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent recognizing(String str) {
        return new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form").putExtra("android.speech.extra.LANGUAGE", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void close(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor == null) {
            return;
        }
        try {
            parcelFileDescriptor.close();
        } catch (IOException e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Captioner implements RecognitionListener, CallCaptions.Listening {
        private static final int MOST_FAILURES = 5;
        private static final long RETRY_MILLIS = 500;
        private final Runnable again = new Runnable() { // from class: app.hushmessenger.extension.PhoneCaptions$Captioner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.session();
            }
        };
        private final Context context;
        private boolean ended;
        private int failures;
        private final CallCaptions.Feed feed;
        private final String language;
        private ParcelFileDescriptor reading;
        private SpeechRecognizer recognizer;

        Captioner(Context context, CallCaptions.Feed feed, String str) {
            this.context = context;
            this.feed = feed;
            this.language = str;
        }

        void start() {
            this.recognizer = SpeechRecognizer.createOnDeviceSpeechRecognizer(this.context);
            this.recognizer.setRecognitionListener(this);
            session();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void session() {
            if (this.ended) {
                return;
            }
            try {
                ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                PhoneCaptions.close(this.reading);
                this.reading = parcelFileDescriptorArrCreatePipe[0];
                this.feed.into(new PipeSink(parcelFileDescriptorArrCreatePipe[1]));
                try {
                    this.recognizer.startListening(PhoneCaptions.recognizing(this.language).putExtra("android.speech.extra.PARTIAL_RESULTS", true).putExtra("android.speech.extra.PREFER_OFFLINE", true).putExtra("android.speech.extra.AUDIO_SOURCE", parcelFileDescriptorArrCreatePipe[0]).putExtra("android.speech.extra.AUDIO_SOURCE_CHANNEL_COUNT", 1).putExtra("android.speech.extra.AUDIO_SOURCE_ENCODING", 2).putExtra("android.speech.extra.AUDIO_SOURCE_SAMPLING_RATE", 16000).putExtra("android.speech.extra.SEGMENTED_SESSION", "android.speech.extra.AUDIO_SOURCE"));
                } catch (RuntimeException e) {
                    failed(MOST_FAILURES, e);
                }
            } catch (IOException e2) {
                CallCaptions.stopped("call_captions_stopped", e2);
            }
        }

        private void later(long j) {
            PhoneCaptions.MAIN.removeCallbacks(this.again);
            if (!this.ended) {
                PhoneCaptions.MAIN.postDelayed(this.again, j);
            }
        }

        private void failed(int i, Throwable th) {
            PhoneCaptions.close(this.reading);
            this.reading = null;
            this.feed.into(null);
            if (this.ended) {
            }
            switch (i) {
                case 6:
                case 7:
                    later(0L);
                    break;
                case 12:
                    CallCaptions.stopped("call_captions_unavailable", null);
                    break;
                case 13:
                    try {
                        this.recognizer.triggerModelDownload(PhoneCaptions.recognizing(this.language));
                        break;
                    } catch (RuntimeException e) {
                    }
                    CallCaptions.stopped("call_captions_downloading", null);
                    break;
                default:
                    int i2 = this.failures + 1;
                    this.failures = i2;
                    if (i2 > MOST_FAILURES) {
                        if (th == null) {
                            th = new IllegalStateException("The recognizer failed " + this.failures + " times in a row, last error " + i);
                        }
                        CallCaptions.stopped("call_captions_stopped", th);
                    } else {
                        later(((long) this.failures) * RETRY_MILLIS);
                    }
                    break;
            }
        }

        @Override // app.hushmessenger.extension.CallCaptions.Listening
        public void end() {
            this.ended = true;
            PhoneCaptions.MAIN.removeCallbacks(this.again);
            this.feed.into(null);
            PhoneCaptions.close(this.reading);
            this.reading = null;
            if (this.recognizer == null) {
                return;
            }
            try {
                this.recognizer.cancel();
            } catch (RuntimeException e) {
            }
            this.recognizer.destroy();
            this.recognizer = null;
        }

        @Override // android.speech.RecognitionListener
        public void onReadyForSpeech(Bundle bundle) {
            PhoneCaptions.close(this.reading);
            this.reading = null;
        }

        @Override // android.speech.RecognitionListener
        public void onBeginningOfSpeech() {
        }

        @Override // android.speech.RecognitionListener
        public void onRmsChanged(float f) {
        }

        @Override // android.speech.RecognitionListener
        public void onBufferReceived(byte[] bArr) {
        }

        @Override // android.speech.RecognitionListener
        public void onEndOfSpeech() {
        }

        @Override // android.speech.RecognitionListener
        public void onError(int i) {
            failed(i, null);
        }

        @Override // android.speech.RecognitionListener
        public void onPartialResults(Bundle bundle) {
            if (!this.ended) {
                CallCaptions.partial(first(bundle));
            }
        }

        @Override // android.speech.RecognitionListener
        public void onSegmentResults(Bundle bundle) {
            if (this.ended) {
                return;
            }
            this.failures = 0;
            CallCaptions.finished(first(bundle));
        }

        @Override // android.speech.RecognitionListener
        public void onResults(Bundle bundle) {
            if (this.ended) {
                return;
            }
            this.failures = 0;
            CallCaptions.finished(first(bundle));
            later(0L);
        }

        @Override // android.speech.RecognitionListener
        public void onEndOfSegmentedSession() {
            this.feed.into(null);
            later(0L);
        }

        @Override // android.speech.RecognitionListener
        public void onEvent(int i, Bundle bundle) {
        }

        private static String first(Bundle bundle) {
            ArrayList<String> stringArrayList = bundle == null ? null : bundle.getStringArrayList("results_recognition");
            return (stringArrayList == null || stringArrayList.isEmpty()) ? "" : stringArrayList.get(0);
        }
    }

    static final class PipeSink implements CallCaptions.Sink {
        private final StructPollfd[] ready;
        private final ParcelFileDescriptor writing;

        PipeSink(ParcelFileDescriptor parcelFileDescriptor) {
            this.writing = parcelFileDescriptor;
            StructPollfd structPollfd = new StructPollfd();
            structPollfd.fd = parcelFileDescriptor.getFileDescriptor();
            structPollfd.events = (short) OsConstants.POLLOUT;
            this.ready = new StructPollfd[]{structPollfd};
        }

        @Override // app.hushmessenger.extension.CallCaptions.Sink
        public int offer(byte[] bArr, int i) throws IOException {
            try {
                this.ready[0].revents = (short) 0;
                if (Os.poll(this.ready, 0) <= 0) {
                    return 0;
                }
                if ((this.ready[0].revents & (OsConstants.POLLERR | OsConstants.POLLHUP)) != 0) {
                    throw new IOException("The recognizer closed its end");
                }
                return Os.write(this.writing.getFileDescriptor(), bArr, 0, i);
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.writing.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Translation implements CallCaptions.Translating {
        private final Translator translator;

        Translation(Translator translator) {
            this.translator = translator;
        }

        @Override // app.hushmessenger.extension.CallCaptions.Translating
        public void translate(String str, final Consumer<String> consumer) throws PackageManager.NameNotFoundException {
            try {
                if (this.translator.isDestroyed()) {
                    consumer.accept(null);
                } else {
                    this.translator.translate(new TranslationRequest.Builder().setTranslationRequestValues(Collections.singletonList(TranslationRequestValue.forText(str))).build(), new CancellationSignal(), PhoneCaptions.ON_MAIN, new Consumer() { // from class: app.hushmessenger.extension.PhoneCaptions$Translation$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            consumer.accept(PhoneCaptions.Translation.text((TranslationResponse) obj));
                        }
                    });
                }
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately("call_captions", "Couldn't translate a caption", e);
                consumer.accept(null);
            }
        }

        private static String text(TranslationResponse translationResponse) {
            CharSequence text;
            if (translationResponse == null || translationResponse.getTranslationStatus() != 0 || translationResponse.getTranslationResponseValues().size() == 0 || (text = translationResponse.getTranslationResponseValues().valueAt(0).getText()) == null) {
                return null;
            }
            return text.toString();
        }

        @Override // app.hushmessenger.extension.CallCaptions.Translating
        public void close() {
            try {
                this.translator.destroy();
            } catch (RuntimeException e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Voice implements CallCaptions.Speaking {
        private static final int MOST_WAITING = 3;
        private boolean closed;
        private final boolean duck;
        private final String language;
        private boolean ready;
        private int said;
        private final TextToSpeech speech;
        private final AtomicInteger pending = new AtomicInteger();
        private final List<String> early = new ArrayList();

        Voice(Context context, String str, boolean z) {
            this.duck = z;
            this.language = str;
            this.speech = new TextToSpeech(context, new TextToSpeech.OnInitListener() { // from class: app.hushmessenger.extension.PhoneCaptions$Voice$$ExternalSyntheticLambda1
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public final void onInit(int i) {
                    this.f$0.m234lambda$0$apphushmessengerextensionPhoneCaptions$Voice(i);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-PhoneCaptions$Voice, reason: not valid java name */
        /* synthetic */ void m234lambda$0$apphushmessengerextensionPhoneCaptions$Voice(final int i) {
            PhoneCaptions.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.PhoneCaptions$Voice$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m235lambda$1$apphushmessengerextensionPhoneCaptions$Voice(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: started, reason: merged with bridge method [inline-methods] */
        public void m235lambda$1$apphushmessengerextensionPhoneCaptions$Voice(int i) {
            if (this.closed) {
                return;
            }
            if ((i == 0 ? this.speech.setLanguage(Locale.forLanguageTag(this.language)) : -1) < 0) {
                CallCaptions.note("call_captions_no_voice");
                close();
                return;
            }
            this.speech.setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build());
            this.speech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: app.hushmessenger.extension.PhoneCaptions.Voice.1
                @Override // android.speech.tts.UtteranceProgressListener
                public void onStart(String str) {
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onDone(String str) {
                    Voice.this.finished();
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onError(String str) {
                    Voice.this.finished();
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onStop(String str, boolean z) {
                    Voice.this.finished();
                }
            });
            this.ready = true;
            Iterator<String> it = this.early.iterator();
            while (it.hasNext()) {
                say(it.next());
            }
            this.early.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finished() {
            this.pending.updateAndGet(new IntUnaryOperator() { // from class: app.hushmessenger.extension.PhoneCaptions$Voice$$ExternalSyntheticLambda0
                @Override // java.util.function.IntUnaryOperator
                public final int applyAsInt(int i) {
                    return Math.max(0, i - 1);
                }
            });
        }

        @Override // app.hushmessenger.extension.CallCaptions.Speaking
        public void say(String str) {
            if (this.closed || str == null || str.isEmpty()) {
                return;
            }
            if (!this.ready) {
                this.early.add(str);
                return;
            }
            int i = this.pending.get() >= MOST_WAITING ? 0 : 1;
            this.pending.incrementAndGet();
            TextToSpeech textToSpeech = this.speech;
            int i2 = this.said;
            this.said = i2 + 1;
            if (textToSpeech.speak(str, i, null, "hush_caption_" + i2) != 0) {
                finished();
            }
        }

        @Override // app.hushmessenger.extension.CallCaptions.Speaking
        public boolean ducking() {
            return this.duck && this.pending.get() > 0;
        }

        @Override // app.hushmessenger.extension.CallCaptions.Speaking
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.pending.set(0);
            this.early.clear();
            try {
                this.speech.stop();
                this.speech.shutdown();
            } catch (RuntimeException e) {
            }
        }
    }
}
