package X;

import android.os.Bundle;
import android.os.Handler;
import android.speech.RecognitionListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: X.MpR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5410MpR implements RecognitionListener {
    public final /* synthetic */ C5043Mfu A00;

    public C5410MpR(C5043Mfu c5043Mfu) {
        this.A00 = c5043Mfu;
    }

    @Override // android.speech.RecognitionListener
    public void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public void onEndOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public void onError(int i) {
        if (i != 7 && i != 6) {
            if (i != 5) {
                C5043Mfu c5043Mfu = this.A00;
                c5043Mfu.A08 = false;
                MZX mzx = c5043Mfu.A04;
                if (mzx != null) {
                    mzx.A00();
                    return;
                }
                return;
            }
            return;
        }
        C5043Mfu c5043Mfu2 = this.A00;
        MZX mzx2 = c5043Mfu2.A04;
        if (mzx2 != null) {
            boolean z = c5043Mfu2.A00 + 1 == 12;
            C5233MkC c5233MkC = mzx2.A00;
            C5043Mfu c5043Mfu3 = (C5043Mfu) c5233MkC.A0E.getValue();
            if (z) {
                c5043Mfu3.A02.post(new N97(c5043Mfu3));
                C5233MkC.A01(c5233MkC, "");
            } else if (c5233MkC.A0G) {
                c5043Mfu3.A02.post(new N98(c5043Mfu3));
            }
        }
    }

    @Override // android.speech.RecognitionListener
    public void onEvent(int i, Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onPartialResults(Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onReadyForSpeech(Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onResults(Bundle bundle) {
        int length;
        Handler handler;
        Runnable runnableC6311NAm;
        Runnable runnableC6309NAk;
        C5043Mfu c5043Mfu = this.A00;
        c5043Mfu.A08 = false;
        if (bundle != null) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            float[] floatArray = bundle.getFloatArray("confidence_scores");
            if (stringArrayList != null && floatArray != null && !stringArrayList.isEmpty() && (length = floatArray.length) != 0) {
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                int size = stringArrayList.size();
                for (int i = 0; i < size; i++) {
                    if (i < length) {
                        String str = stringArrayList.get(i);
                        csz.A0a(str);
                        linkedHashMapA13.put(4HW.A15(str), Float.valueOf(floatArray[i]));
                    }
                }
                List listA00 = NCK.A00(linkedHashMapA13.entrySet(), 13);
                Iterator it = listA00.iterator();
                while (true) {
                    if (it.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(it);
                        String strA0p = 001.A0p(entryA1A);
                        if (18k.A02(entryA1A.getValue()) > 0.7d) {
                            if (C5043Mfu.A01(strA0p, c5043Mfu.A06)) {
                                handler = c5043Mfu.A02;
                                runnableC6309NAk = new RunnableC6309NAk(c5043Mfu, strA0p);
                            } else if (C5043Mfu.A01(strA0p, c5043Mfu.A07)) {
                                handler = c5043Mfu.A02;
                                runnableC6309NAk = new RunnableC6310NAl(c5043Mfu, strA0p);
                            }
                            runnableC6311NAm = runnableC6309NAk;
                        }
                        handler.post(runnableC6311NAm);
                        return;
                    }
                    handler = c5043Mfu.A02;
                    runnableC6311NAm = new RunnableC6311NAm(c5043Mfu, listA00);
                    handler.post(runnableC6311NAm);
                    return;
                }
            }
        }
        MZX mzx = c5043Mfu.A04;
        if (mzx != null) {
            mzx.A00();
        }
    }

    @Override // android.speech.RecognitionListener
    public void onRmsChanged(float f) {
    }
}
