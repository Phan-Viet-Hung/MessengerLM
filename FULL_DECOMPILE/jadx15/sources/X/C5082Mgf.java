package X;

import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mgf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5082Mgf {
    public static final MZB A05 = new MZB();
    public 0MK A00;
    public cOZ A01;
    public File A02;
    public File A03;
    public Function1 A04;

    public static final void A00(C5082Mgf c5082Mgf, File file) {
        try {
            try {
                cOZ coz = c5082Mgf.A01;
                if (coz != null) {
                    coz.release();
                }
            } catch (RuntimeException e) {
                AbstractC1603L6w.A1H((Rmz) 18k.A0n(c5082Mgf.A00), "voice_recorder_release_failed", "StatusAudioRecorder", e);
            }
            c5082Mgf.A01 = null;
            c5082Mgf.A02 = null;
            if (file != null) {
                file.delete();
            }
        } catch (Throwable th) {
            c5082Mgf.A01 = null;
            c5082Mgf.A02 = null;
            throw th;
        }
    }

    public final float A01() {
        int iC9U;
        try {
            cOZ coz = this.A01;
            if (coz == null || (iC9U = coz.C9U()) <= 0) {
                return 0.0f;
            }
            return Dhg.A00((20.0f * ((float) Math.log10(iC9U / 32767.0f))) - (-40.0f), 30.0f);
        } catch (RuntimeException unused) {
            return 0.0f;
        }
    }
}
