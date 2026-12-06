package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import com.fbpay.w3c.CardDetails;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6561NMj extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6561NMj(65P r2, C3507LuB c3507LuB, InterfaceC6739NTh interfaceC6739NTh, int i) {
        super(0);
        this.$t = i;
        this.A00 = interfaceC6739NTh;
        this.A02 = c3507LuB;
        this.A01 = r2;
        this.A03 = "meta-ai://chat";
    }

    /* JADX WARN: Code duplicated, block: B:43:0x019a A[DONT_INVERT, PHI: r2
      0x019a: PHI (r2v9 java.lang.String) = (r2v8 java.lang.String), (r2v13 java.lang.String) binds: [B:40:0x0190, B:42:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f9  */
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        M2Y bbtVar;
        CharSequence charSequence;
        InterfaceC6722NSq interfaceC6722NSq;
        InterfaceC6739NTh interfaceC6739NTh;
        InterfaceC6707NSb interfaceC6707NSb;
        1PS r0;
        switch (this.$t) {
            case 0:
                if (emu.A0B(emu.A04((ContactValuesModel) null, this.A03, (String) null, (String) null, (String) null, (String) null, (String) null, ((C2736Lhk) this.A02).A00.A0I().A06.A01))) {
                    001.A07().post(new RunnableC6289N9q((2Gk) this.A01, (1Pz) this.A00));
                }
                i = 13;
                return C6566NMo.A00(i);
            case TonePalette.NEUTRAL /* 1 */:
                CardDetails cardDetailsA04 = emu.A04((ContactValuesModel) null, (String) null, (String) null, this.A03, (String) null, (String) null, (String) null, ((C2736Lhk) this.A02).A00.A0I().A06.A01);
                if (MQY.A00(cardDetailsA04.A07, cardDetailsA04.A08)) {
                    001.A07().post(new RunnableC6290N9r((2Gk) this.A01, (1Pz) this.A00));
                }
                i = 14;
                return C6566NMo.A00(i);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Context context = (Context) this.A00;
                cMv cmv = (cMv) ((a3v) this.A02).A01.getValue();
                String str = this.A03;
                bcO bco = (bcO) this.A01;
                18n.A1B(context, cmv, str, bco);
                bbtVar = new bbt();
                ((bbt) bbtVar).A00 = context;
                ((bbt) bbtVar).A01 = cmv;
                ((bbt) bbtVar).A03 = str;
                ((bbt) bbtVar).A02 = bco;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bbtVar;
            case 3:
                LHM lhm = (LHM) this.A02;
                C5087Mgl c5087Mgl = lhm.A03;
                String str2 = c5087Mgl.A01;
                String str3 = str2;
                if (str2 == null) {
                    str3 = lhm.A04;
                    if (str3.length() <= 0) {
                        str3 = null;
                    } else if (str3 == null) {
                        str3 = null;
                    }
                } else if (str3 == null) {
                    str3 = null;
                }
                NSB nsb = (NSB) this.A00;
                if (nsb != null) {
                    1PS r5 = ((2Gk) this.A01).A0D;
                    if (FDSProfilePhoto.A04(lhm.A01.A08).sizeDip < EnumC4133MDc.SIZE_24.sizeDip || (interfaceC6722NSq = nsb.AQv(r5).A00) == null) {
                        charSequence = null;
                    } else {
                        charSequence = ((LH2) interfaceC6722NSq).A00;
                        if (charSequence == null) {
                            throw 001.A0P();
                        }
                        if (charSequence.equals("FDS_BADGE_BUILDABLE_AX_LABEL_FIX_ME") || charSequence.equals("FDS_ACTIVITY_BADGE_AX_LABEL_FIX_ME") || QJX.A19(charSequence)) {
                            charSequence = null;
                        }
                    }
                } else {
                    charSequence = null;
                }
                String strA0g = AbstractC1604L6x.A0g(str3, charSequence);
                return (strA0g.length() <= 0 || strA0g.equals(str2)) ? c5087Mgl : new C5087Mgl(strA0g, c5087Mgl.A02, c5087Mgl.A03);
            case 4:
                Function1 function1 = (Function1) this.A01;
                if (function1 == null) {
                    return new W0s((Typeface) this.A02, "");
                }
                Integer num = (Integer) this.A00;
                Typeface typeface = (Typeface) this.A02;
                csz.A0p(typeface);
                String str4 = this.A03;
                csz.A0g(function1);
                bbtVar = new M2Y(str4, "link");
                bbtVar.A01 = num;
                bbtVar.A00 = typeface;
                bbtVar.A02 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bbtVar;
            case 5:
                C3282LqY.A03((65P) this.A01, (C3282LqY) this.A02, (C5090Mgp) this.A00, this.A03, null);
                return Unit.INSTANCE;
            case 6:
                InterfaceC6739NTh interfaceC6739NTh2 = (InterfaceC6739NTh) this.A00;
                C3580LvN c3580LvN = (C3580LvN) this.A02;
                InterfaceC6707NSb interfaceC6707NSb2 = c3580LvN.A01;
                Context context2 = ((8em) this.A01).A00.A0B;
                interfaceC6739NTh2.ECH(context2, interfaceC6707NSb2, this.A03);
                InterfaceC6707NSb interfaceC6707NSb3 = c3580LvN.A01;
                csz.A0n(interfaceC6707NSb3);
                C3916M4g c3916M4g = C3916M4g.A00;
                interfaceC6739NTh2.DjR(context2, interfaceC6707NSb3);
                return Unit.INSTANCE;
            case 7:
                interfaceC6739NTh = (InterfaceC6739NTh) this.A00;
                interfaceC6707NSb = ((C3580LvN) this.A02).A01;
                r0 = ((8em) this.A01).A00;
                interfaceC6739NTh.ECI(r0.A0B, interfaceC6707NSb, this.A03);
                return Unit.INSTANCE;
            case 8:
                C3581LvO c3581LvO = (C3581LvO) this.A02;
                InterfaceC6707NSb interfaceC6707NSb4 = c3581LvO.A02;
                if (interfaceC6707NSb4 != null) {
                    InterfaceC6739NTh interfaceC6739NTh3 = (InterfaceC6739NTh) this.A00;
                    8em r1 = (8em) this.A01;
                    String str5 = this.A03;
                    Context context3 = r1.A00.A0B;
                    interfaceC6739NTh3.ECH(context3, interfaceC6707NSb4, str5);
                    csz.A0n(c3581LvO.A02);
                    C3916M4g c3916M4g2 = C3916M4g.A00;
                    interfaceC6739NTh3.DjR(context3, interfaceC6707NSb4);
                }
                return Unit.INSTANCE;
            case 9:
                InterfaceC6707NSb interfaceC6707NSb5 = ((C3581LvO) this.A02).A02;
                if (interfaceC6707NSb5 != null) {
                    ((InterfaceC6739NTh) this.A00).ECI(((8em) this.A01).A00.A0B, interfaceC6707NSb5, this.A03);
                }
                return Unit.INSTANCE;
            case 10:
                InterfaceC6739NTh interfaceC6739NTh4 = (InterfaceC6739NTh) this.A00;
                C3507LuB c3507LuB = (C3507LuB) this.A02;
                1Rt r2 = C3507LuB.A03;
                InterfaceC6707NSb interfaceC6707NSb6 = c3507LuB.A01;
                65P r3 = (65P) this.A01;
                interfaceC6739NTh4.ECH(Fv3.A05(r3), interfaceC6707NSb6, this.A03);
                InterfaceC6707NSb interfaceC6707NSb7 = c3507LuB.A01;
                Context contextA05 = Fv3.A05(r3);
                csz.A0n(interfaceC6707NSb7);
                C3916M4g c3916M4g3 = C3916M4g.A00;
                interfaceC6739NTh4.DjR(contextA05, interfaceC6707NSb7);
                return Unit.INSTANCE;
            case 11:
                interfaceC6739NTh = (InterfaceC6739NTh) this.A00;
                C3507LuB c3507LuB2 = (C3507LuB) this.A02;
                1Rt r4 = C3507LuB.A03;
                interfaceC6707NSb = c3507LuB2.A01;
                r0 = ((65P) this.A01).BMg();
                interfaceC6739NTh.ECI(r0.A0B, interfaceC6707NSb, this.A03);
                return Unit.INSTANCE;
            case 12:
                AbstractC1601L6u.A1D((Context) this.A00, (InterfaceC6707NSb) this.A01, C5219Mjx.A00, this.A02, this.A03);
                return Unit.INSTANCE;
            case 13:
                C3691LxB c3691LxB = (C3691LxB) this.A02;
                if (c3691LxB.A04 != null) {
                    View view = (View) this.A01;
                    String str6 = this.A03;
                    View viewFindViewWithTag = view.findViewWithTag(str6);
                    if (viewFindViewWithTag != null) {
                        1Y8.A0T(viewFindViewWithTag, (MQH) this.A00, (Integer) null, str6, c3691LxB.A07);
                    }
                }
                return Unit.INSTANCE;
            default:
                AoM aoMA0u = AbstractC1601L6u.A0u(0Rv.A0M);
                AbstractC4953MeN.A01(aoMA0u, this.A03);
                C3635LwH c3635LwH = (C3635LwH) this.A02;
                float[] fArr = C3635LwH.A0E;
                aoMA0u.A09("entity_type", c3635LwH.A02.name());
                N6L n6l = (N6L) this.A01;
                String str7 = n6l.A0F;
                if (str7 != null) {
                    aoMA0u.A09("post_id", str7);
                }
                N6L.A00(aoMA0u, n6l);
                aoMA0u.A05(c3635LwH.A01);
                aoMA0u.A03();
                C5309Mm7 c5309Mm7 = (C5309Mm7) this.A00;
                if (c5309Mm7 != null) {
                    Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
                    while (itA0i.hasNext() && !Fv9.A1X(Hq8.class, itA0i)) {
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6561NMj(Object obj, Object obj2, Object obj3, String str, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = str;
        this.A02 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6561NMj(8em r2, C3580LvN c3580LvN, InterfaceC6739NTh interfaceC6739NTh, int i) {
        super(0);
        this.$t = i;
        this.A00 = interfaceC6739NTh;
        this.A02 = c3580LvN;
        this.A01 = r2;
        this.A03 = "meta-ai://chat";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6561NMj(Context context, a3v a3vVar, bcO bco) {
        super(0);
        this.$t = 2;
        this.A00 = context;
        this.A02 = a3vVar;
        this.A03 = "";
        this.A01 = bco;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6561NMj(LHM lhm, 2Gk r3, String str) {
        super(0);
        this.$t = 3;
        this.A02 = lhm;
        this.A00 = null;
        this.A03 = str;
        this.A01 = r3;
    }
}
