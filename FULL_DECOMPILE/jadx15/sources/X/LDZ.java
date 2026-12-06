package X;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDZ extends ViewModel {
    public Application A00;
    public Bundle A01;
    public InterfaceC6707NSb A02;
    public 7HQ A03;
    public InterfaceC6738NTg A04;
    public MetaAILoggingParams A05;
    public MetaAINuxRepository A06;
    public EnumC4132MDb A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Yoq A0C;
    public Fuk A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4237MHm A00(LDZ ldz) throws 0Up {
        switch (ldz.A07.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
                return EnumC4237MHm.CREATE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 6:
                return EnumC4237MHm.WRITE;
            case 4:
            case 5:
                return EnumC4237MHm.EDIT;
            case 8:
                return EnumC4237MHm.MUSIC;
            case 15:
                return EnumC4237MHm.AI_VOICE;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4245MHu A01(LDZ ldz) throws 0Up {
        switch (ldz.A07.ordinal()) {
            case 0:
            case 4:
            case 5:
                return AbstractC5295Mlp.A00(ImagineSource.valueOf(ldz.A0A));
            case TonePalette.NEUTRAL /* 1 */:
                return EnumC4245MHu.A0C;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 6:
                return AbstractC4963MeX.A00(AbstractC4964MeY.A00(ldz.A0A));
            case 7:
            case 13:
            case 14:
                return EnumC4245MHu.A0n;
            case 8:
                String str = ldz.A0A;
                if (str.equals("FB_STORIES_CREATION")) {
                    return EnumC4245MHu.A0A;
                }
                throw 001.A0O(str);
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
            case 18:
                return EnumC4245MHu.A0B;
            case 16:
                return EnumC4245MHu.A11;
            case 17:
                return EnumC4245MHu.A08;
            default:
                throw 18k.A1A();
        }
    }

    public static 1Rt A02(1Rt r2, LDZ ldz) {
        return 2H1.A09(2H1.A0E(r2, ldz.A0B()), ldz.A0A());
    }

    public static final C5168Mi7 A03(Context context, T1k t1k, MEJ mej, Function0 function0, boolean z) {
        csz.A0q(mej, 0);
        VNK vnk = new VNK(1.0f, false);
        T1k t1k2 = T1k.A03;
        Integer num = 0Rv.A0N;
        CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
        fixedAlpha.A00 = 0.5f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3916M4g c3916M4g = C3916M4g.A00;
        return new C5168Mi7(t1k2, t1k, 18k.A1Y(1B2.A09(), 36319600664656811L) ? MUT.A00(context, MGY.A1t) : null, null, fixedAlpha, vnk, mej, null, null, num, function0, 48, true, false, 18k.A1Y(1B2.A09(), 36319600664656811L), false, z, true, false);
    }

    public static final C5341Mml A04(MEJ mej, String str, boolean z) {
        boolean zA1Q = 18m.A1Q(str, mej);
        MGV mgv = MGV.A0b;
        long jA08 = 2J6.A08();
        1Rt r5 = 2H1.A0a(1Rt.A02, Fv5.A0o(), Fv5.A0l());
        QJa qJa = QJa.A00;
        return new C5341Mml(null, null, r5, null, mej, null, null, M9I.A00, null, MGY.A2d, null, mgv, str, null, null, qJa, null, null, null, jA08, false, false, false, false, z, false, false, false, zA1Q, false);
    }

    public static final boolean A05(LDZ ldz) {
        if (!A08(ldz)) {
            return false;
        }
        String str = ldz.A0A;
        return AbstractC4964MeY.A00(str) == 0Rv.A00 || AbstractC4964MeY.A00(str) == 0Rv.A01;
    }

    public static final boolean A06(LDZ ldz) {
        if (!A08(ldz)) {
            return false;
        }
        Integer numA00 = AbstractC4964MeY.A00(ldz.A0A);
        return numA00 == 0Rv.A03 || numA00 == 0Rv.A1G || numA00 == 0Rv.A1P || numA00 == 0Rv.A02 || numA00 == 0Rv.A04 || numA00 == 0Rv.A05 || numA00 == 0Rv.A06 || numA00 == 0Rv.A08 || numA00 == 0Rv.A09 || numA00 == 0Rv.A0D;
    }

    public static final boolean A07(LDZ ldz) {
        return A08(ldz) && AbstractC4964MeY.A00(ldz.A0A) == 0Rv.A0G;
    }

    public static final boolean A08(LDZ ldz) {
        EnumC4132MDb enumC4132MDb = ldz.A07;
        return enumC4132MDb == EnumC4132MDb.WRITE_WITH_AI || enumC4132MDb == EnumC4132MDb.WRITE_WITH_AI_MMLLM || enumC4132MDb == EnumC4132MDb.WRITE_WITH_AI_E2EE;
    }

    public static final boolean A09(LDZ ldz) {
        if (!A05(ldz) && !A06(ldz) && !A07(ldz)) {
            return false;
        }
        csz.A0n(ldz.A02);
        C3916M4g c3916M4g = C3916M4g.A00;
        return 18k.A1Y(1B2.A06(), 72341001750388450L) || 18k.A1Y(1B2.A06(), 72341001750257376L) || 18k.A1Y(1B2.A06(), 72341001750322913L);
    }

    public final long A0A() {
        int i;
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal == 9) {
            i = 300;
        } else if (iOrdinal == 12 || iOrdinal == 10) {
            i = 233;
        } else if (iOrdinal == 11) {
            i = 132;
        } else if (iOrdinal == 1) {
            i = 90;
        } else if (iOrdinal != 8) {
            i = 120;
            if (iOrdinal != 15) {
                i = 144;
            }
        } else {
            i = 164;
        }
        return Fv3.A04(i);
    }

    public final long A0B() {
        int i;
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal == 9 || iOrdinal == 12 || iOrdinal == 10) {
            return 2J6.A0d(300);
        }
        if (iOrdinal == 11) {
            i = 132;
        } else if (iOrdinal == 8) {
            i = 292;
        } else if (iOrdinal != 15) {
            switch (iOrdinal) {
                case TonePalette.NEUTRAL /* 1 */:
                    i = 90;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 3:
                    i = 196;
                    break;
                default:
                    i = 144;
                    break;
            }
        } else {
            i = 120;
        }
        return Fv3.A04(i);
    }

    public final 7HS A0C() {
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal != 9) {
            if (iOrdinal == 11) {
                return 7HS.A0B;
            }
            if (iOrdinal != 1) {
                return iOrdinal != 8 ? 7HS.A24 : 7HS.A1W;
            }
        }
        return 7HS.A1Y;
    }

    public final String A0D() {
        Application application;
        int i;
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal == 9) {
            application = this.A00;
            i = 2132029935;
        } else if (iOrdinal == 12) {
            application = this.A00;
            i = 2132029901;
        } else {
            if (iOrdinal == 10) {
                csz.A0n(this.A02);
                return "";
            }
            if (iOrdinal == 11) {
                application = this.A00;
                i = 2132019744;
            } else if (iOrdinal == 1) {
                application = this.A00;
                i = 2132029644;
            } else if (iOrdinal == 8) {
                application = this.A00;
                i = 2132029617;
            } else {
                if (iOrdinal == 15) {
                    csz.A0n(this.A02);
                    return "";
                }
                application = this.A00;
                i = 2132029982;
            }
        }
        return application.getString(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A0E() throws 0Up {
        InterfaceC6738NTg interfaceC6738NTg = this.A04;
        N50.A01(A00(this), A01(this), (N50) interfaceC6738NTg, "meta_ai_nux_close_skip", this.A0B, null, 4NS.A0N());
    }

    public final void A0F() {
        InterfaceC6738NTg interfaceC6738NTg = this.A04;
        N50.A01(A00(this), A01(this), (N50) interfaceC6738NTg, "meta_ai_nux_impression", this.A0B, null, 4NS.A0N());
    }

    public final void A0G() {
        InterfaceC6738NTg interfaceC6738NTg = this.A04;
        N50.A01(A00(this), A01(this), (N50) interfaceC6738NTg, "meta_ai_nux_not_now_clicked", this.A0B, null, 4NS.A0N());
        Yoq yoq = this.A0C;
        Dhg.A1K(yoq, (Object) null, new C5111MhB(M9N.A00, ((C5111MhB) yoq.getValue()).A01));
        this.A0G = false;
    }

    public final void A0H() {
        5zU viewModelScope;
        fum nif;
        MetaAINuxRepository metaAINuxRepository = this.A06;
        EnumC4132MDb enumC4132MDb = this.A07;
        csz.A0q(enumC4132MDb, 0);
        C3916M4g c3916M4g = C3916M4g.A00;
        if (metaAINuxRepository.A00.getSharedPreferences("MetaAINuxImpressionCache", 0).getBoolean(MetaAINuxRepository.A01(enumC4132MDb), false)) {
            Yoq yoq = this.A0C;
            C5111MhB c5111MhB = (C5111MhB) yoq.getValue();
            M9K m9k = new M9K();
            m9k.A00 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Dhg.A1K(yoq, (Object) null, new C5111MhB(m9k, c5111MhB.A01));
            return;
        }
        if (this.A0I) {
            viewModelScope = ViewModelKt.getViewModelScope(this);
            nif = new NHW(this, null);
        } else {
            A0F();
            Yoq yoq2 = this.A0C;
            Dhg.A1K(yoq2, (Object) null, new C5111MhB(M9L.A00, ((C5111MhB) yoq2.getValue()).A01));
            if (this.A0F) {
                return;
            }
            viewModelScope = ViewModelKt.getViewModelScope(this);
            nif = new NIF(this, null, 58);
        }
        1G9.A07(nif, viewModelScope);
    }

    public final void A0I(boolean z) {
        this.A0E = z;
        if (z) {
            InterfaceC6738NTg interfaceC6738NTg = this.A04;
            N50.A01(A00(this), A01(this), (N50) interfaceC6738NTg, "meta_ai_nux_action", this.A0B, null, 4NS.A0N());
            if (this.A0F) {
                NIF.A07(this, ViewModelKt.getViewModelScope(this), 57);
            }
        }
        Yoq yoq = this.A0C;
        C5111MhB c5111MhB = (C5111MhB) yoq.getValue();
        M9K m9k = new M9K();
        m9k.A00 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Dhg.A1K(yoq, (Object) null, new C5111MhB(m9k, c5111MhB.A01));
    }
}
