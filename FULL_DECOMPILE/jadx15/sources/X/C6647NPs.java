package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NPs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6647NPs extends Vuw implements 1X5 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6647NPs(2Gk r2, NSE nse, C3475Ltf c3475Ltf, int i, boolean z) {
        super(6);
        this.$t = i;
        if (i != 0) {
            this.A02 = c3475Ltf;
            this.A03 = z;
            this.A01 = r2;
        } else {
            this.A01 = r2;
            this.A02 = c3475Ltf;
            this.A03 = z;
        }
        this.A00 = nse;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
        C5110MhA c5110MhA = (C5110MhA) obj2;
        if (this.$t != 0) {
            int iA00 = 001.A00(obj3);
            Function0 function0 = (Function0) obj4;
            int iA01 = 001.A00(obj5);
            int iA02 = 001.A00(obj6);
            boolean zA1Q = 18m.A1Q(imagineGeneratedMedia, c5110MhA);
            csz.A0g(function0);
            C3475Ltf c3475Ltf = (C3475Ltf) this.A02;
            c3475Ltf.A0A.invoke(C6121N2v.A00);
            C3475Ltf.A03((2Gk) this.A01, (NSE) this.A00, c3475Ltf, imagineGeneratedMedia, c5110MhA, function0, c3475Ltf.A0A, iA00, 0, 0, iA01, iA02, false, zA1Q, !this.A03);
        } else {
            int iA03 = 001.A00(obj3);
            int iA04 = 001.A00(obj4);
            int iA05 = 001.A00(obj5);
            Function0 function1 = (Function0) obj6;
            boolean zA1U = 18m.A1U(imagineGeneratedMedia, c5110MhA);
            csz.A0q(function1, 5);
            boolean z = false;
            boolean zA0q = 002.A0q(iA03 & 112, 48);
            int i = iA03 & 7;
            2Gk r8 = (2Gk) this.A01;
            int i2 = -Fv5.A02(r8, i == 5 ? 2 : 4);
            int iFzs = zA0q ? -r8.Fzs(2J6.A0G()) : r8.Fzs(2J6.A09());
            C3475Ltf c3475Ltf2 = (C3475Ltf) this.A02;
            if (c3475Ltf2.A0B && AbstractC1601L6u.A1Z(imagineGeneratedMedia) && (!imagineGeneratedMedia.A01.A00() || 18m.A1b(c3475Ltf2.A08))) {
                z = true;
            }
            C3475Ltf.A03(r8, (NSE) this.A00, c3475Ltf2, imagineGeneratedMedia, c5110MhA, function1, c3475Ltf2.A0A, iA03, i2, iFzs, iA04, iA05, z, zA1U, !this.A03);
        }
        return Unit.INSTANCE;
    }
}
