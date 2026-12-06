package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel;

import X.04M;
import X.0V3;
import X.18k;
import X.18l;
import X.19I;
import X.1HI;
import X.39C;
import X.4PK;
import X.5Bx;
import X.7HZ;
import X.AbstractC4281MJe;
import X.C2495Ld6;
import X.C2511LdM;
import X.C2533LeH;
import X.C3826LzO;
import X.C5313MmG;
import X.C6356NCf;
import X.Dhg;
import X.FXv;
import X.Fuk;
import X.HqC;
import X.NQU;
import X.QJb;
import X.Scg;
import X.Yod;
import X.Yoq;
import X.csz;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiBotImmersivePreviewTabViewModel extends AndroidViewModel {
    public Application A00;
    public 7HZ A01;
    public FbUserSession A02;
    public 19I A03;
    public 19I A04;
    public 19I A05;
    public 19I A06;
    public AiBotImmersiveRepository A07;
    public Set A08;
    public 0V3 A09;
    public 4PK A0A;
    public Scg A0B;
    public Yoq A0C;
    public Fuk A0D;
    public boolean A0E;

    public static C5313MmG A00(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel) {
        return (C5313MmG) aiBotImmersivePreviewTabViewModel.A06.A00.get();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    public static final 1HI A01(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, 5Bx r7) {
        FXv fXv;
        if (r7 instanceof FXv) {
            fXv = (FXv) r7;
            if (fXv.$t == 1) {
                int i = fXv.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    fXv.A00 = i - Integer.MIN_VALUE;
                } else {
                    fXv = new FXv(aiBotImmersivePreviewTabViewModel, r7, 1);
                }
            } else {
                fXv = new FXv(aiBotImmersivePreviewTabViewModel, r7, 1);
            }
        } else {
            fXv = new FXv(aiBotImmersivePreviewTabViewModel, r7, 1);
        }
        Object obj = fXv.A01;
        1HI r3 = 1HI.A02;
        int i2 = fXv.A00;
        if (i2 == 0) {
            04M.A01(obj);
            19I.A0H(aiBotImmersivePreviewTabViewModel.A03);
            boolean zA1Y = 18k.A1Y(18l.A0M(aiBotImmersivePreviewTabViewModel.A02), 72339696085503687L);
            Fuk fuk = aiBotImmersivePreviewTabViewModel.A07.A0B;
            C6356NCf c6356NCf = new C6356NCf(aiBotImmersivePreviewTabViewModel, zA1Y);
            fXv.A02 = zA1Y;
            fXv.A00 = 1;
            if (fuk.collect(c6356NCf, fXv) == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        throw Dhg.A0r();
    }

    public static final void A02(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, boolean z) {
        ThreadKey threadKey;
        C2495Ld6 c2495Ld6A06 = aiBotImmersivePreviewTabViewModel.A06();
        if (c2495Ld6A06 == null || (threadKey = c2495Ld6A06.A0B) == null) {
            return;
        }
        4PK r2 = aiBotImmersivePreviewTabViewModel.A0A;
        C2533LeH c2533LeH = new C2533LeH();
        c2533LeH.A00 = threadKey;
        c2533LeH.A01 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.G1D(c2533LeH);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    public static final void A03(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, boolean z) {
        Object value;
        NQU nqu;
        Yod yod;
        int i;
        boolean z2;
        String str;
        int i2;
        boolean z3;
        Yoq yoq = aiBotImmersivePreviewTabViewModel.A0C;
        do {
            value = yoq.getValue();
            C2511LdM c2511LdM = (C2511LdM) value;
            nqu = c2511LdM.A02;
            yod = c2511LdM.A04;
            i = c2511LdM.A00;
            z2 = c2511LdM.A05;
            str = c2511LdM.A03;
            i2 = c2511LdM.A01;
            csz.A0n(nqu);
            csz.A0o(yod);
        } while (!yoq.AYl(value, new C2511LdM(nqu, str, yod, i, i2, z2, z)));
        if (!aiBotImmersivePreviewTabViewModel.A0E || z) {
            return;
        }
        C5313MmG c5313MmGA00 = A00(aiBotImmersivePreviewTabViewModel);
        7HZ r8 = aiBotImmersivePreviewTabViewModel.A01;
        C2495Ld6 c2495Ld6A06 = aiBotImmersivePreviewTabViewModel.A06();
        String str2 = c2495Ld6A06 != null ? c2495Ld6A06.A0I : null;
        C2495Ld6 c2495Ld6A07 = aiBotImmersivePreviewTabViewModel.A06();
        String str3 = c2495Ld6A07 != null ? c2495Ld6A07.A0D : null;
        C2495Ld6 c2495Ld6A08 = aiBotImmersivePreviewTabViewModel.A06();
        String str4 = c2495Ld6A08 != null ? c2495Ld6A08.A0H : null;
        int i3 = ((C2511LdM) aiBotImmersivePreviewTabViewModel.A0D.getValue()).A00;
        String str5 = aiBotImmersivePreviewTabViewModel.A07.A05;
        C2495Ld6 c2495Ld6A09 = aiBotImmersivePreviewTabViewModel.A06();
        if (c2495Ld6A09 != null) {
            z3 = c2495Ld6A09.A00();
        }
        long jA01 = C5313MmG.A01(str2);
        long jA00 = C5313MmG.A00(str3);
        if (str3 == null) {
            str4 = null;
        }
        C5313MmG.A04(r8, c5313MmGA00, Long.valueOf(jA01), Long.valueOf(jA00), "video_intro_paused", str4, str5, C5313MmG.A03(true, true, z3), 39C.A03("agent_index", String.valueOf(i3)), 0);
    }

    public static final boolean A04(C2495Ld6 c2495Ld6, AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel) {
        return c2495Ld6 != null && HqC.A0P(aiBotImmersivePreviewTabViewModel.A03).A0n(aiBotImmersivePreviewTabViewModel.A02, c2495Ld6.A0B);
    }

    public static boolean A05(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel) {
        C2495Ld6 c2495Ld6A06 = aiBotImmersivePreviewTabViewModel.A06();
        return c2495Ld6A06 != null && c2495Ld6A06.A0f && A04(aiBotImmersivePreviewTabViewModel.A06(), aiBotImmersivePreviewTabViewModel);
    }

    public final C2495Ld6 A06() {
        AbstractC4281MJe abstractC4281MJe = (AbstractC4281MJe) QJb.A13(((C2511LdM) this.A0C.getValue()).A04, ((C2511LdM) this.A0C.getValue()).A00);
        if (abstractC4281MJe == null || !(abstractC4281MJe instanceof C3826LzO)) {
            return null;
        }
        return ((C3826LzO) abstractC4281MJe).A00;
    }
}
