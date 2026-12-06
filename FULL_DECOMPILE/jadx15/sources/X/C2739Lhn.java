package X;

import android.content.Context;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lhn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2739Lhn extends 1NX {
    public Handler A00;
    public 09m A01;
    public FtS A02;

    public 1Jx render(2Gk r29) {
        ady adyVar;
        csz.A0q(r29, 0);
        r29.A09(1949139975, 0);
        try {
            Function1 function1A02 = C6610NOh.A02(r29, this, 67);
            1js r13 = 1js.A0M;
            Integer num = 0Rv.A00;
            F7Z f7z = this.A02;
            Context context = r29.A0D.A0B;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(f7z.BXe(context), null, num);
            if (f7z instanceof F7V) {
                adyVar = ady.AIV;
            } else if (f7z instanceof F7T) {
                adyVar = ady.AFR;
            } else if (f7z instanceof F7Z) {
                adyVar = ady.A4G;
            } else if (f7z instanceof F7S) {
                adyVar = ady.A4I;
            } else if (f7z instanceof F7I) {
                adyVar = ady.ACA;
            } else if (f7z instanceof F7b) {
                adyVar = ady.AB0;
            } else if (f7z instanceof F7a) {
                adyVar = ady.AJw;
            } else if (f7z instanceof F7Q) {
                adyVar = ady.A1Z;
            } else if (f7z instanceof F7F) {
                adyVar = ady.A3x;
            } else {
                adyVar = f7z instanceof F7K ? ady.ALL : ady.A8J;
            }
            return new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, new C5593MsP(adyVar, ((f7z instanceof F7Z) && csz.areEqual(f7z.BXe(context), 2ZT.A0I(r29, 2132017208))) ? EnumC4250MHz.FILLED : EnumC4250MHz.OUTLINE, EnumC4106MCa.A02), null, r13, (C1836LHj) C1836LHj.A00.A0I(f7z.BXe(context)), null, c5078MgbA00, null, null, null, num, num, num, num, num, C6616NOn.A02(function1A02, this, 7), null, true);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
