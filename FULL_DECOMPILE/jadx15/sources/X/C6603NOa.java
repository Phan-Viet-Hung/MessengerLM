package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.fbpay.w3c.CardDetails;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NOa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6603NOa extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6603NOa(Object obj, Object obj2, Object obj3, String str, int i) {
        super(1);
        this.$t = i;
        this.A03 = str;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        C1697LAn c1697LAn;
        MGY mgy;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        int i;
        C1697LAn c1697LAn2;
        Object obj5;
        Object obj6;
        String str2;
        int i2;
        C6553NMb c6553NMb;
        Object obj7;
        String str3;
        switch (this.$t) {
            case 0:
                Uic uic = (Uic) obj;
                csz.A0n(uic);
                C3186Lp0 c3186Lp0 = (C3186Lp0) this.A02;
                c3186Lp0.A06.setValue(uic.A00());
                boolean zA0E = emu.A0E((CardDetails) this.A00, uic.A00());
                c3186Lp0.A02.setValue(Fv3.A0t(zA0E));
                if (zA0E && this.A03.length() == 0) {
                    001.A07().post(new RunnableC6282N9j(c3186Lp0, (2Gk) this.A01));
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                2Or r3 = (2Or) obj;
                csz.A0p(r3);
                String str4 = this.A03;
                Zy2 zy2 = (Zy2) this.A02;
                String str5 = zy2.A06;
                csz.A0n(str5);
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(str5);
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                String queryParameter = null;
                if (uriA04 != null && uriA04.isHierarchical()) {
                    queryParameter = uriA04.getQueryParameter("utm_campaign");
                }
                6WG r4 = 6WG.A01(queryParameter);
                boolean zA05 = XgT.A05((Context) this.A00, 18k.A09(1B2.A06(), 72623309951207042L));
                String str6 = zy2.A09;
                aXq axq = zy2.A00;
                csz.A0o(str4);
                csz.A0i(axq);
                r3.A0F("event_name", str4);
                r3.A0B(Wst.A02, 4HV.A00(1497));
                r3.A0D("is_hatch_installed", Boolean.valueOf(zA05));
                r3.A0B(r4.interactionSource, 4HV.A00(1535));
                r3.A0B(r4.surface, "surface");
                int iOrdinal = axq.ordinal();
                if (iOrdinal == 0) {
                    str3 = "compact";
                } else {
                    if (iOrdinal != 1) {
                        throw 18k.A1A();
                    }
                    str3 = "takeover";
                }
                ((0dB) r3).A00.A8a("event_extra_data", ANT.A0q("mp_surface", Fv2.A00(344), 02y.A00("layout", str3), 02y.A00("promo_type", "inbox_management")));
                if (str6 == null) {
                    return r3;
                }
                r3.A0F("session_id", str6);
                return r3;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((Rq7) ANS.A0j(this.A01)).A04((Context) this.A00, (Bundle) null, this.A03, "FACEBOOK_QUICKSILVER_MODULE", false);
                Runnable runnable = (Runnable) this.A02;
                if (runnable != null) {
                    runnable.run();
                }
                return Unit.INSTANCE;
            case 3:
                csz.A0q(obj, 0);
                String str7 = this.A03;
                MGV mgv = (MGV) this.A02;
                return new C3489Ltt(null, null, 2H1.A0C(Fv3.A0T(), Fv5.A06(((1Nv) this.A01).A00)), 1QN.A07, null, 1RT.A03, (MGY) this.A00, mgv, GqK.A00, str7, null, null, null, null, null, 0, 0, 0, false, false, false, false);
            case 4:
                c1697LAn2 = (C1697LAn) obj;
                csz.A0n(c1697LAn2);
                c6553NMb = new C6553NMb(this.A01, this.A02, this.A03, 26);
                obj7 = this.A00;
                AbstractC5254Mkg.A03(c1697LAn2, null, null, c6553NMb, (Function1) obj7);
                return Unit.INSTANCE;
            case 5:
                c1697LAn = (C1697LAn) obj;
                csz.A0n(c1697LAn);
                mgy = MGY.A1x;
                obj3 = this.A00;
                obj2 = this.A01;
                obj4 = this.A02;
                str = this.A03;
                i = 4;
                MUV.A00(c1697LAn, mgy, new C6603NOa(obj3, obj2, obj4, str, i));
                return Unit.INSTANCE;
            case 6:
                long j = C3608Lvp.A05;
                FoaLinkLauncher.A00.A00(Fv3.A06(this.A01), ((C3608Lvp) this.A02).A01, 0Rv.A0Y, 0Rv.A01, this.A03);
                return Unit.INSTANCE;
            case 7:
                InterfaceC7026Nbv interfaceC7026Nbv = (InterfaceC7026Nbv) this.A01;
                if (interfaceC7026Nbv != null) {
                    Context contextA04 = Fv4.A04(this.A00);
                    String str8 = this.A03;
                    C3586LvT c3586LvT = (C3586LvT) this.A02;
                    java.util.Map map = C3586LvT.A04;
                    String str9 = c3586LvT.A00.A07;
                    if (str9 == null) {
                        str9 = "video/mp4";
                    }
                    interfaceC7026Nbv.FLM(contextA04, str8, str9);
                }
                return Unit.INSTANCE;
            case 8:
                1RE r2 = AbstractC1601L6u.A0j(obj);
                C3691LxB c3691LxB = (C3691LxB) this.A02;
                Object[] objArr = {c3691LxB.A07, Boolean.valueOf(c3691LxB.A0C), c3691LxB.A02, c3691LxB.A06};
                String str10 = this.A03;
                Object obj8 = this.A01;
                Object obj9 = this.A00;
                r2.A02(new Fka(obj9, obj8, c3691LxB, str10, 7), objArr);
                r2.A02(new NPU(c3691LxB, str10, 4), ANR.A1b(c3691LxB.A0D));
                r2.A02(new NPU(c3691LxB, str10, 5), new Object[]{c3691LxB.A03});
                r2.A02(new C6627NOy(c3691LxB, obj9, str10, 4), new Object[]{c3691LxB.A05, c3691LxB.A04});
                r2.A02(new C6627NOy(c3691LxB, obj9, str10, 5), new Object[]{c3691LxB.A08});
                return Unit.INSTANCE;
            case 9:
                c1697LAn2 = (C1697LAn) obj;
                csz.A0n(c1697LAn2);
                obj5 = this.A00;
                obj6 = this.A02;
                str2 = this.A03;
                i2 = 30;
                c6553NMb = new C6553NMb(obj5, obj6, str2, i2);
                obj7 = this.A01;
                AbstractC5254Mkg.A03(c1697LAn2, null, null, c6553NMb, (Function1) obj7);
                return Unit.INSTANCE;
            case 10:
                c1697LAn = (C1697LAn) obj;
                csz.A0n(c1697LAn);
                mgy = MGY.A1x;
                obj2 = this.A01;
                obj3 = this.A00;
                obj4 = this.A02;
                str = this.A03;
                i = 9;
                MUV.A00(c1697LAn, mgy, new C6603NOa(obj3, obj2, obj4, str, i));
                return Unit.INSTANCE;
            case 11:
                c1697LAn2 = (C1697LAn) obj;
                csz.A0n(c1697LAn2);
                obj5 = this.A00;
                obj6 = this.A02;
                str2 = this.A03;
                i2 = 31;
                c6553NMb = new C6553NMb(obj5, obj6, str2, i2);
                obj7 = this.A01;
                AbstractC5254Mkg.A03(c1697LAn2, null, null, c6553NMb, (Function1) obj7);
                return Unit.INSTANCE;
            case 12:
                c1697LAn = (C1697LAn) obj;
                csz.A0n(c1697LAn);
                mgy = MGY.A1x;
                obj2 = this.A01;
                obj3 = this.A00;
                obj4 = this.A02;
                str = this.A03;
                i = 11;
                MUV.A00(c1697LAn, mgy, new C6603NOa(obj3, obj2, obj4, str, i));
                return Unit.INSTANCE;
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6603NOa(2Ks r2, C3691LxB c3691LxB, MQH mqh) {
        super(1);
        this.$t = 8;
        this.A02 = c3691LxB;
        this.A03 = "IMPLEMENTATION";
        this.A01 = r2;
        this.A00 = mqh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6603NOa(65P r2, C2806Lis c2806Lis, Function1 function1) {
        super(1);
        this.$t = 5;
        this.A00 = function1;
        this.A01 = r2;
        this.A02 = c2806Lis;
        this.A03 = "https://www.meta.com/help/artificial-intelligence/948583263661526/";
    }
}
