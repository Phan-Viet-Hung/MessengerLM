package com.meta.metaai.voicecard.nux.impl.fb.fragment;

import X.04M;
import X.0MK;
import X.0Rv;
import X.0Uz;
import X.0V3;
import X.18k;
import X.18v;
import X.19p;
import X.1G9;
import X.1HI;
import X.1Jx;
import X.1PS;
import X.1Y8;
import X.3Bf;
import X.4So;
import X.5Bx;
import X.7HQ;
import X.7HR;
import X.AbstractC1602L6v;
import X.C3035LmZ;
import X.C6436NGe;
import X.C6609NOg;
import X.Fv8;
import X.GgE;
import X.Gsf;
import X.InterfaceC6738NTg;
import X.LDM;
import X.LDN;
import X.LDZ;
import X.MAB;
import X.MAC;
import X.MCO;
import X.MXJ;
import X.MZI;
import X.N50;
import X.NHT;
import X.NMD;
import X.csz;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FbMetaAIVoiceNuxFragment extends MigBottomSheetDialogFragment {
    public MXJ A00;
    public final 7HQ A02;
    public final 0V3 A03;
    public final 0V3 A04;
    public final 0V3 A05;
    public final 0V3 A06;
    public final 0V3 A07;
    public final 7HR A08;
    public final 0MK A01 = 18v.A00(81927);
    public final MZI A09 = new MZI();

    public FbMetaAIVoiceNuxFragment() {
        7HR r0 = 1Y8.A0A("IMPLEMENTATION");
        this.A08 = r0;
        this.A02 = r0.A00;
        Integer num = 0Rv.A0C;
        this.A05 = 0Uz.A00(num, NMD.A00(this, 23));
        this.A03 = 0Uz.A00(num, NMD.A00(this, 21));
        NMD nmdA00 = NMD.A00(this, 22);
        0V3 r2 = 0Uz.A00(num, NMD.A00(NMD.A00(this, 27), 28));
        this.A04 = AbstractC1602L6v.A0R(r2, NMD.A00(r2, 29), nmdA00, 18k.A1D(LDZ.class), 26);
        NMD nmdA01 = NMD.A00(this, 34);
        0V3 r3 = 0Uz.A00(num, NMD.A00(NMD.A00(this, 30), 31));
        this.A07 = AbstractC1602L6v.A0R(r3, NMD.A00(r3, 32), nmdA01, 18k.A1D(LDN.class), 27);
        NMD nmdA02 = NMD.A00(this, 33);
        0V3 r4 = 0Uz.A00(num, NMD.A00(NMD.A00(this, 24), 25));
        this.A06 = AbstractC1602L6v.A0R(r4, NMD.A00(r4, 26), nmdA02, 18k.A1D(LDM.class), 25);
    }

    public Gsf A1p() {
        return new GgE();
    }

    public 1Jx A23(1PS r8) {
        FbUserSession fbUserSessionA0H = ((19p) 18k.A0n(this.A01)).A0H();
        LDM ldm = (LDM) this.A06.getValue();
        LDN ldn = (LDN) this.A07.getValue();
        LDZ ldz = (LDZ) this.A04.getValue();
        7HQ r2 = this.A02;
        7HR r0 = this.A08;
        csz.A0n(fbUserSessionA0H);
        Fv8.A1R(ldm, ldn, ldz, r2, r0);
        C3035LmZ c3035LmZ = new C3035LmZ();
        c3035LmZ.A00 = fbUserSessionA0H;
        c3035LmZ.A04 = ldm;
        c3035LmZ.A05 = ldn;
        c3035LmZ.A03 = ldz;
        c3035LmZ.A02 = r2;
        c3035LmZ.A01 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3035LmZ;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    public Object A25(Function1 function1, 5Bx r7) {
        C6436NGe c6436NGeA00;
        if (r7 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r7;
            if (c6436NGeA00.$t == 29) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r7, 29);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r7, 29);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r7, 29);
        }
        Object obj = c6436NGeA00.A02;
        1HI r2 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            MZI mzi = this.A09;
            C6609NOg c6609NOgA01 = C6609NOg.A01(function1, 62);
            C6436NGe.A02(c6436NGeA00);
            if (mzi.A00(this, c6436NGeA00, c6609NOgA01) == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    public void onDismiss(DialogInterface dialogInterface) {
        Integer num;
        Object obj;
        boolean z;
        csz.A0q(dialogInterface, 0);
        super/*X.09m*/.onDismiss(dialogInterface);
        0V3 r1 = this.A06;
        LDM ldm = (LDM) r1.getValue();
        3Bf r4 = ldm.A07;
        Object value = r4.getValue();
        MCO mco = MCO.COMPLETED;
        if (value != mco) {
            Object value2 = r4.getValue();
            MCO mco2 = MCO.DISMISSED;
            if (value2 != mco2) {
                ldm.A04 = (MCO) r4.getValue();
                3Bf.A00((Object) null, mco2, r4);
                MCO mco3 = ldm.A04;
                MCO mco4 = MCO.VOICE_SELECTOR_STARTED;
                InterfaceC6738NTg interfaceC6738NTg = ldm.A03;
                if (mco3 == mco4) {
                    N50.A00(null, 4So.A02, null, (N50) interfaceC6738NTg, "skip", null, 0, 76, 7);
                } else {
                    interfaceC6738NTg.EBE(ldm.A01, false);
                }
            }
        }
        LDN ldn = (LDN) this.A07.getValue();
        LDN.A00(ldn);
        try {
            MediaPlayer mediaPlayer = ldn.A01;
            mediaPlayer.reset();
            mediaPlayer.release();
        } catch (IllegalStateException unused) {
        }
        MXJ mxj = this.A00;
        if (mxj != null) {
            LDM ldm2 = (LDM) r1.getValue();
            Object value3 = ldm2.A07.getValue();
            MCO mco5 = ldm2.A04;
            if (value3 != mco) {
                if (mco5 == MCO.VOICE_SELECTOR_STARTED) {
                    num = 0Rv.A01;
                }
                MAB mab = new MAB();
                mab.A00 = num;
                obj = mab;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                mxj.A00.invoke(obj);
            }
            if (mco5 != MCO.NUX_DECLINED) {
                Boolean bool = ldm2.A05;
                if (mco5 != MCO.VOICE_SELECTOR_STARTED && mco5 != MCO.VOICE_SELECTOR_SELECTED) {
                    z = mco5 == MCO.VOICE_SELECTOR_SKIPPED;
                }
                MAC mac = new MAC();
                mac.A00 = bool;
                mac.A01 = z;
                obj = mac;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            mxj.A00.invoke(obj);
            num = 0Rv.A00;
            MAB mab2 = new MAB();
            mab2.A00 = num;
            obj = mab2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            mxj.A00.invoke(obj);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        1G9.A07(new NHT(this, null, 4), LifecycleOwnerKt.getLifecycleScope(this));
    }
}
