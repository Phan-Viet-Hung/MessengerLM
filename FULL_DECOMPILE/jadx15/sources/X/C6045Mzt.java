package X;

import android.content.Context;
import android.graphics.Typeface;
import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6045Mzt implements InterfaceC7000NbT {
    public final 3IL A00;
    public final Integer A01;

    public C6045Mzt(3IL r1, Integer num) {
        csz.A0n(num);
        csz.A0o(r1);
        this.A01 = num;
        this.A00 = r1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NSW
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C4426MPb FZM(Context context, NS1 ns1) throws 0Up {
        Integer num;
        boolean zA1U = 18m.A1U(context, ns1);
        1f1 r2 = AbstractC5250Mkc.A03(ns1);
        switch (this.A01.intValue()) {
            case 0:
                num = 0Rv.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                num = 0Rv.A01;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                num = 0Rv.A05;
                break;
            case 3:
                num = 0Rv.A06;
                break;
            case 4:
                num = 0Rv.A07;
                break;
            case 5:
                num = 0Rv.A0L;
                break;
            case 6:
                num = 0Rv.A0M;
                break;
            case 7:
                num = 0Rv.A0P;
                break;
            case 8:
                num = 0Rv.A0Q;
                break;
            case 9:
                num = 0Rv.A0R;
                break;
            case 10:
                num = 0Rv.A0T;
                break;
            default:
                throw 18k.A1A();
        }
        2RE r7 = AbstractC1652L8t.A00(r2).G1L(num);
        int iA01 = AbstractC5250Mkc.A01(this.A00, ns1);
        String str = ((6IX) r7.A04).value;
        Typeface typefaceA02 = Vxg.A02(context, L9F.A00(context, str, zA1U ? 1 : 0), MQd.A00(r7.A03), zA1U);
        csz.A0a(typefaceA02);
        float f = r7.A00;
        float f2 = r7.A01;
        NQH nqh = r7.A02;
        C4426MPb c4426MPb = new C4426MPb();
        c4426MPb.A03 = typefaceA02;
        c4426MPb.A00 = f;
        c4426MPb.A01 = f2;
        c4426MPb.A04 = nqh;
        c4426MPb.A02 = iA01;
        c4426MPb.A05 = zA1U;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4426MPb;
    }
}
