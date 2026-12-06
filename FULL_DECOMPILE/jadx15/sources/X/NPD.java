package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.meta.hatch.shopping.model.ProductDetailsPresentation;
import com.meta.hatch.shopping.model.ShoppingSecondaryAction;
import com.meta.hatch.ui.chat.actions.InstacartProductDetailsSheetKey;
import com.meta.hatch.ui.chat.client.HatchChatClient;
import com.meta.hatch.ui.status.browser.data.HatchComputerRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPD extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPD(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        super(2);
        this.$t = i;
        this.A05 = obj3;
        this.A01 = obj5;
        this.A02 = obj6;
        this.A00 = obj4;
        this.A04 = obj8;
        this.A03 = obj2;
        this.A07 = obj;
        this.A06 = obj7;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:113:0x0390 A[PHI: r0
      0x0390: PHI (r0v2 X.0TC) = (r0v1 X.0TC), (r0v3 X.0TC) binds: [B:109:0x0347, B:87:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:8:0x0039  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        0TC r0;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        Object obj3;
        switch (this.$t) {
            case 0:
                LyricsEntry lyricsEntry = (LyricsEntry) obj;
                boolean zA1V = 001.A1V(obj2);
                csz.A0n(lyricsEntry);
                Fv3.A1Y(this.A02, lyricsEntry);
                if (zA1V) {
                    long j = lyricsEntry.A01;
                    TkS tkS = (TkS) this.A07;
                    long j2 = tkS.A06.A00 - tkS.A00;
                    if (j > j2) {
                        j = j2;
                    }
                    C4695Ma2 c4695Ma2 = (C4695Ma2) this.A06;
                    TkS.A05((2np) this.A05, (2Vu) this.A04, (2Vu) this.A03, (2Vu) this.A00, (62i) this.A01, tkS, c4695Ma2, j * c4695Ma2.A04, true);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r0 = (0T5) obj;
                int iA00 = 001.A00(obj2);
                if (r0.FrG(iA00 & 1, Dhj.A1D(iA00))) {
                    ProductDetailsPresentation productDetailsPresentation = (ProductDetailsPresentation) this.A05;
                    Ftq ftq = (Ftq) this.A07;
                    Yod yod = ((E02) ftq.getValue()).A02;
                    boolean z4 = ((E02) ftq.getValue()).A05;
                    Yod yod2 = ((E02) ftq.getValue()).A01;
                    boolean z5 = ((E02) ftq.getValue()).A06;
                    boolean z6 = ((E02) ftq.getValue()).A03;
                    InstacartProductDetailsSheetKey instacartProductDetailsSheetKey = (InstacartProductDetailsSheetKey) this.A01;
                    ShoppingSecondaryAction shoppingSecondaryAction = instacartProductDetailsSheetKey.A04;
                    String str2 = shoppingSecondaryAction != null ? shoppingSecondaryAction.A01 : null;
                    Dla dla = (Dla) this.A02;
                    Dwb dwb = dla.A04;
                    boolean zAVw = r0.AVw(dla);
                    0TC r14 = r0;
                    Object objA0K = 0TC.A0K(r14);
                    if (zAVw || objA0K == 0T4.A00) {
                        objA0K = new DiD(dla, 57);
                        0TC.A0y(r14, objA0K);
                    }
                    Function0 function0 = (fuo) objA0K;
                    Object obj4 = this.A00;
                    boolean zAVw2 = r0.AVw(obj4);
                    Object objA0K2 = 0TC.A0K(r14);
                    if (zAVw2 || objA0K2 == 0T4.A00) {
                        objA0K2 = new DiE(obj4, 44);
                        0TC.A0y(r14, objA0K2);
                    }
                    Function1 function1 = (fuo) objA0K2;
                    Object obj5 = this.A04;
                    boolean zA1T = Dhg.A1T(r0, instacartProductDetailsSheetKey, r0.AVw(obj5) | r0.AVu(productDetailsPresentation));
                    Object objA0K3 = 0TC.A0K(r14);
                    if (zA1T || objA0K3 == 0T4.A00) {
                        objA0K3 = new Ffz(3, productDetailsPresentation, obj5, instacartProductDetailsSheetKey);
                        0TC.A0y(r14, objA0K3);
                    }
                    Evl.A01(r0, (YhE) this.A03, productDetailsPresentation, dwb, str2, function0, function1, (fum) objA0K3, XYn.A00(r0, new Fmj(this.A06, 11), -930784713), yod, yod2, 0, 48, 0, z4, z5, z6);
                } else {
                    r0.Fug();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r0 = (0T5) obj;
                int iA01 = 001.A00(obj2);
                if (r0.FrG(iA01 & 1, Dhj.A1D(iA01))) {
                    HatchChatClient hatchChatClient = (HatchChatClient) this.A02;
                    EuP.A01(r0, (FF3) this.A01, (HatchComputerRepository) hatchChatClient.A0L.getValue(), XYn.A00(r0, new Fkn(4, this.A05, this.A07, this.A00, this.A03, this.A04, hatchChatClient, this.A06), 695035086), hatchChatClient.A03.A0U, 3072);
                } else {
                    r0.Fug();
                }
                return Unit.INSTANCE;
            default:
                8em r1 = (8em) obj;
                AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) obj2;
                boolean zA1Q = 18m.A1Q(r1, abstractC4684MZl);
                boolean zA1T2 = 001.A1T(abstractC4684MZl.A00());
                2Vu r6 = (2Vu) this.A04;
                boolean zA1T3 = 001.A1T(r6.getValue());
                Number number = (Number) r6.getValue();
                int i = abstractC4684MZl.A00;
                if (number != null) {
                    z = number.intValue() == i;
                }
                if (zA1T2 && zA1T3) {
                    z2 = z ? false : true;
                }
                if ((abstractC4684MZl instanceof C3936M5b) || (abstractC4684MZl instanceof C3935M5a)) {
                    C3581LvO c3581LvO = (C3581LvO) this.A07;
                    return C3581LvO.A03(r1, (1Rt) this.A02, (1Rt) 001.A0W((java.util.Map) this.A03, i), c3581LvO, abstractC4684MZl, new C6631NPc(6, c3581LvO, abstractC4684MZl, r6), z2, false);
                }
                if (abstractC4684MZl instanceof M5Y) {
                    List list = ((M5Y) abstractC4684MZl).A00;
                    C3581LvO c3581LvO2 = (C3581LvO) this.A07;
                    float f = c3581LvO2.A03 == ImageAspectRatio.PORTRAIT ? 0.9f : 1.25f;
                    Function3 function3 = (Function3) this.A06;
                    fum fumVar = c3581LvO2.A0I;
                    Function0 function2 = c3581LvO2.A0D;
                    1Rt r2 = Fv3.A0T();
                    4HX.A1O(list, function3, fumVar);
                    C3021LmL c3021LmL = new C3021LmL();
                    c3021LmL.A02 = list;
                    c3021LmL.A00 = f;
                    c3021LmL.A05 = function3;
                    c3021LmL.A04 = fumVar;
                    c3021LmL.A03 = function2;
                    c3021LmL.A01 = r2;
                    obj3 = c3021LmL;
                } else if (abstractC4684MZl instanceof M5Z) {
                    M5Z m5z = (M5Z) abstractC4684MZl;
                    String str3 = m5z.A01;
                    String str4 = m5z.A00;
                    1Rt r3 = 2H1.A0U(Fv3.A0T(), Fv5.A0m());
                    csz.A0n(str3);
                    csz.A0o(str4);
                    C2799Lil c2799Lil = new C2799Lil();
                    c2799Lil.A02 = str3;
                    c2799Lil.A01 = str4;
                    c2799Lil.A00 = r3;
                    obj3 = c2799Lil;
                } else {
                    if (!(abstractC4684MZl instanceof M5W)) {
                        if (!(abstractC4684MZl instanceof M5X)) {
                            throw 18k.A1A();
                        }
                        int iOrdinal = ((M5X) abstractC4684MZl).A00.ordinal();
                        if (iOrdinal == zA1Q) {
                            C3581LvO c3581LvO3 = (C3581LvO) this.A07;
                            return new C3284Lqa(c3581LvO3.A08, c3581LvO3.A09, c3581LvO3.A07);
                        }
                        if (iOrdinal != 0) {
                            throw 18k.A1A();
                        }
                        C3581LvO c3581LvO4 = (C3581LvO) this.A07;
                        InterfaceC6707NSb interfaceC6707NSb = c3581LvO4.A02;
                        if (interfaceC6707NSb != null) {
                            csz.A0n(interfaceC6707NSb);
                            C3916M4g c3916M4g = C3916M4g.A00;
                            str = "meta-ai://chat";
                        } else {
                            str = "";
                        }
                        Fdz fdz = new Fdz(c3581LvO4, 100);
                        InterfaceC6707NSb interfaceC6707NSb2 = c3581LvO4.A02;
                        if (interfaceC6707NSb2 != null) {
                            z3 = ((InterfaceC6739NTh) this.A00).E1N(r1.A00.A0B, interfaceC6707NSb2, str) == zA1Q;
                        }
                        Object obj6 = this.A00;
                        String str5 = str;
                        C6561NMj c6561NMj = new C6561NMj(obj6, r1, c3581LvO4, str5, 8);
                        C6561NMj c6561NMj2 = new C6561NMj(obj6, r1, c3581LvO4, str5, 9);
                        InterfaceC6707NSb interfaceC6707NSb3 = c3581LvO4.A02;
                        String strA0I = 2ZT.A0I(r1, 2132029170);
                        if (interfaceC6707NSb3 != null) {
                            String strA0k = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb3), 1225827401930572337L);
                            if (strA0k.length() != 0) {
                                strA0I = strA0k;
                            }
                        }
                        InterfaceC6707NSb interfaceC6707NSb4 = c3581LvO4.A02;
                        String strA0I2 = 2ZT.A0I(r1, 2132029169);
                        if (interfaceC6707NSb4 != null) {
                            String strA0k2 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb4), 1225827401930637874L);
                            if (strA0k2.length() != 0) {
                                strA0I2 = strA0k2;
                            }
                        }
                        InterfaceC6707NSb interfaceC6707NSb5 = c3581LvO4.A02;
                        String strA0I3 = 2ZT.A0I(r1, 2132029168);
                        if (interfaceC6707NSb5 != null) {
                            String strA0k3 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb5), 1225827401930768947L);
                            if (strA0k3.length() != 0) {
                                strA0I3 = strA0k3;
                            }
                        }
                        InterfaceC6707NSb interfaceC6707NSb6 = c3581LvO4.A02;
                        String strA0I4 = 2ZT.A0I(r1, 2132029167);
                        if (interfaceC6707NSb6 != null) {
                            String strA0k4 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb6), 1225827401930834484L);
                            if (strA0k4.length() != 0) {
                                strA0I4 = strA0k4;
                            }
                        }
                        InterfaceC6707NSb interfaceC6707NSb7 = c3581LvO4.A02;
                        return new C3444LtA(interfaceC6707NSb7 != null ? C5340Mmk.A02(interfaceC6707NSb7) : 7HS.A1i, strA0I, strA0I2, strA0I3, strA0I4, fdz, c6561NMj, c6561NMj2, zA1Q ? 1 : 0, z3);
                    }
                    Function1 function4 = (Function1) this.A01;
                    Function1 function5 = (Function1) this.A05;
                    MGY mgy = MGY.A2d;
                    MGV mgv = MGV.A1k;
                    MGY mgy2 = MGY.A0M;
                    csz.A0q(function4, 0);
                    C3137LoD c3137LoD = new C3137LoD();
                    c3137LoD.A06 = function4;
                    c3137LoD.A08 = function5;
                    c3137LoD.A07 = null;
                    c3137LoD.A09 = null;
                    c3137LoD.A0A = zA1Q;
                    c3137LoD.A04 = mgy;
                    c3137LoD.A05 = mgv;
                    c3137LoD.A03 = mgy2;
                    c3137LoD.A00 = 2132029210;
                    c3137LoD.A01 = 2132029735;
                    c3137LoD.A02 = 2132029886;
                    obj3 = c3137LoD;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
        }
    }
}
