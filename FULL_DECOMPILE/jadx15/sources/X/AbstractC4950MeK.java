package X;

import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;

/* JADX INFO: renamed from: X.MeK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4950MeK {
    public static final C4840McX A00(MQC mqc) {
        csz.A0q(mqc, 0);
        String str = mqc.A05;
        String str2 = mqc.A07;
        String str3 = mqc.A06;
        String str4 = mqc.A08;
        return new C4840McX(null, null, mqc.A02, MGL.IMAGINE, str, str2, str4, mqc.A0A, mqc.A09, null, null, str3, null, mqc.A0B, 4HX.A0v(Integer.valueOf(mqc.A01), mqc.A00), false);
    }

    public static final ImagineCanvasImage A01(C4840McX c4840McX, boolean z) {
        csz.A0n(c4840McX);
        String str = c4840McX.A04;
        String str2 = c4840McX.A0C;
        02y r0 = c4840McX.A0E;
        int iA0E = AbstractC1602L6v.A0E(r0);
        int iA0D = AbstractC1602L6v.A0D(r0);
        return new ImagineCanvasImage(c4840McX.A02, c4840McX.A03, str, str2, c4840McX.A09, c4840McX.A0A, c4840McX.A06, c4840McX.A08, c4840McX.A07, c4840McX.A05, c4840McX.A0B, c4840McX.A0D, iA0E, iA0D, z);
    }
}
