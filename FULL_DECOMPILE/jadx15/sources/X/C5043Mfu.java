package X;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.speech.SpeechRecognizer;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: X.Mfu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5043Mfu {
    public int A00;
    public Context A01;
    public Handler A02;
    public SpeechRecognizer A03;
    public MZX A04;
    public C5410MpR A05;
    public Set A06;
    public Set A07;
    public boolean A08;

    public static final void A00(C5043Mfu c5043Mfu) {
        if (c5043Mfu.A08 || c5043Mfu.A00 == 12) {
            return;
        }
        Context context = c5043Mfu.A01;
        csz.A0n(context);
        if (07q.A00(context, "android.permission.RECORD_AUDIO") != 0) {
            c5043Mfu.A02.post(new N99(c5043Mfu));
            return;
        }
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            c5043Mfu.A02.post(new N9A(c5043Mfu));
        }
        try {
            if (c5043Mfu.A03 == null) {
                SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(context);
                c5043Mfu.A03 = speechRecognizerCreateSpeechRecognizer;
                if (speechRecognizerCreateSpeechRecognizer != null) {
                    speechRecognizerCreateSpeechRecognizer.setRecognitionListener(c5043Mfu.A05);
                }
            }
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.LANGUAGE", new Locale("en-US"));
            intent.putExtra("android.speech.extra.MAX_RESULTS", 5);
            intent.putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", 5000L);
            SpeechRecognizer speechRecognizer = c5043Mfu.A03;
            if (speechRecognizer != null) {
                speechRecognizer.startListening(intent);
            }
            c5043Mfu.A08 = true;
        } catch (Exception e) {
            c5043Mfu.A02.post(new RunnableC6312NAn(c5043Mfu, e));
        }
    }

    public static final boolean A01(String str, Set set) {
        if (!set.contains(str)) {
            List listA17 = QJX.A17(str, new String[]{" "}, 0);
            if (!listA17.isEmpty()) {
                Iterator it = listA17.iterator();
                while (it.hasNext()) {
                    if (!set.contains(4HW.A15(001.A0n(it)))) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
