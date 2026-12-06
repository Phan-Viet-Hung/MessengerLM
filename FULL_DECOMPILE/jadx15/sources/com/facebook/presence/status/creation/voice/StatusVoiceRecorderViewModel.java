package com.facebook.presence.status.creation.voice;

import X.0Bb;
import X.0I6;
import X.0Jq;
import X.0Rv;
import X.18v;
import X.195;
import X.1EX;
import X.1Eu;
import X.1F2;
import X.1G9;
import X.1hc;
import X.1w6;
import X.1wG;
import X.1wI;
import X.1wL;
import X.1wV;
import X.1wd;
import X.1wn;
import X.1xV;
import X.3Bd;
import X.3Bf;
import X.4PK;
import X.5Bx;
import X.5Jf;
import X.5zU;
import X.AbstractC1600L6t;
import X.BUu;
import X.BUx;
import X.C2504LdF;
import X.C4354MMe;
import X.C4822McE;
import X.C5082Mgf;
import X.C5972MyZ;
import X.C6559NMh;
import X.Dhg;
import X.Dhh;
import X.Dhj;
import X.Di0;
import X.EnumC4074MAu;
import X.FbT;
import X.FcZ;
import X.Fuk;
import X.L8I;
import X.M1X;
import X.NHX;
import X.NIB;
import X.NIC;
import X.NIX;
import X.NIY;
import X.Rmz;
import X.Scg;
import X.Yoq;
import X.bP6;
import X.csz;
import android.app.Application;
import android.media.AudioManager;
import android.os.SystemClock;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.voice.StatusAudioRecordingController;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusVoiceRecorderViewModel extends AndroidViewModel {
    public 5Jf A00;
    public boolean A01;
    public long A02;
    public final C4354MMe A03;
    public final C4822McE A04;
    public final StatusAudioRecordingController A05;
    public final 4PK A06;
    public final 4PK A07;
    public final 4PK A08;
    public final Scg A09;
    public final Scg A0A;
    public final Scg A0B;
    public final Yoq A0C;
    public final Fuk A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusVoiceRecorderViewModel(Application application) {
        super(application);
        csz.A0q(application, 0);
        File file = new File(application.getFilesDir(), "status_audio");
        Di0 di0 = new Di0(91);
        C5082Mgf c5082Mgf = new C5082Mgf();
        c5082Mgf.A03 = file;
        c5082Mgf.A04 = di0;
        c5082Mgf.A00 = 18v.A00(82143);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1F2 r4 = 1EX.A08();
        FcZ fcZ = FcZ.A00;
        NIY niyA13 = AbstractC1600L6t.A13(C5082Mgf.A05, 33);
        StatusAudioRecordingController statusAudioRecordingController = new StatusAudioRecordingController();
        statusAudioRecordingController.A01 = c5082Mgf;
        statusAudioRecordingController.A04 = r4;
        statusAudioRecordingController.A02 = fcZ;
        statusAudioRecordingController.A03 = niyA13;
        statusAudioRecordingController.A0A = new 1w6();
        M1X m1x = M1X.A00;
        3Bf r0 = 3Bd.A00(m1x);
        statusAudioRecordingController.A08 = r0;
        statusAudioRecordingController.A09 = Dhg.A10((5Jf) null, r0);
        Integer num = 0Rv.A00;
        1hc r1 = 1wV.A01(num, (Function1) null, -2);
        statusAudioRecordingController.A06 = r1;
        statusAudioRecordingController.A07 = 1wd.A02(r1);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = statusAudioRecordingController;
        5zU viewModelScope = ViewModelKt.getViewModelScope(this);
        NIX nix = NIX.A00;
        C4822McE c4822McE = new C4822McE();
        c4822McE.A02 = viewModelScope;
        c4822McE.A01 = nix;
        3Bf r2 = Dhg.A11(new C2504LdF(0.0f, false, false));
        c4822McE.A04 = r2;
        c4822McE.A05 = Dhg.A10((5Jf) null, r2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c4822McE;
        C6559NMh c6559NMhA02 = C6559NMh.A02(this, 144);
        C4354MMe c4354MMe = new C4354MMe();
        c4354MMe.A00 = application;
        c4354MMe.A04 = c6559NMhA02;
        Object systemService = application.getSystemService("audio");
        c4354MMe.A01 = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        BUx bUx = new BUx(4);
        BUu bUu = new BUu();
        bUu.A01(1);
        bUu.A03(1);
        bUx.A02(bUu.A00());
        bUx.A01(new bP6(c4354MMe, 2));
        c4354MMe.A02 = bUx.A00();
        c4354MMe.A03 = new 0Bb(new 0Jq[]{new C5972MyZ(c4354MMe, 2)});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c4354MMe;
        1hc r3 = 1wV.A01(num, (Function1) null, -2);
        this.A07 = r3;
        this.A0A = 1wG.A03(new Scg[]{statusAudioRecordingController.A07, 1wd.A02(r3)});
        1hc r5 = 1wV.A01(num, (Function1) null, -2);
        this.A08 = r5;
        this.A0B = 1wd.A02(r5);
        1hc r6 = 1wV.A01(num, (Function1) null, -2);
        this.A06 = r6;
        this.A09 = 1wd.A02(r6);
        3Bf r7 = Dhh.A0z(false);
        this.A0C = r7;
        Fuk fuk = statusAudioRecordingController.A09;
        csz.A0q(fuk, 0);
        this.A0D = 1wL.A02(m1x, ViewModelKt.getViewModelScope(this), Dhh.A0S(1wn.A03(new FbT(11, (5Bx) null), fuk, r7)), 1wI.A00);
        5zU r8 = Dhj.A0p(this, num, 1EX.A00(), new NIB(application, this, (5Bx) null, 79), ViewModelKt.getViewModelScope(this));
        L8I l8iA0R = L8I.A0R(this, null, 85);
        1Eu r9 = 1Eu.A00;
        1G9.A03(num, r9, L8I.A0R(this, null, 86), Dhj.A0p(this, num, r9, l8iA0R, r8));
        this.A02 = -2000L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a A[Catch: 063 -> 0x00f8, Exception -> 0x00fd, CancellationException -> 0x0102, TryCatch #2 {063 -> 0x00f8, CancellationException -> 0x0102, Exception -> 0x00fd, blocks: (B:31:0x00a5, B:32:0x00a8, B:26:0x0084, B:28:0x008a, B:34:0x00b1, B:35:0x00bb, B:37:0x00c1, B:39:0x00c9, B:40:0x00cd, B:41:0x00d5, B:43:0x00db, B:45:0x00e5, B:47:0x00eb, B:50:0x00f3, B:24:0x0077, B:25:0x007a, B:21:0x0054), top: B:60:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00a2 -> B:32:0x00a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object A00(com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel r9, X.5Bx r10) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel.A00(com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel, X.5Bx):java.lang.Object");
    }

    public static final void A01(StatusVoiceRecorderViewModel statusVoiceRecorderViewModel) {
        C4822McE c4822McE = statusVoiceRecorderViewModel.A04;
        if (((C2504LdF) c4822McE.A05.getValue()).A01) {
            return;
        }
        if (statusVoiceRecorderViewModel.A03.A01()) {
            c4822McE.A02();
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - statusVoiceRecorderViewModel.A02 >= 2000) {
            statusVoiceRecorderViewModel.A08.G1D(Unit.INSTANCE);
        }
        statusVoiceRecorderViewModel.A02 = jUptimeMillis;
    }

    public static final void A02(Throwable th) {
        0I6 r0 = ((Rmz) 195.A02(82143)).A01("voice_recording_sweep_skipped", "StatusVoiceRecorderViewModel", (String) null, (String) null);
        if (r0 != null) {
            r0.Ffh(th);
            r0.report();
        }
    }

    public final void A03() {
        StatusAudioRecordingController statusAudioRecordingController = this.A05;
        1G9.A07(new NIC(statusAudioRecordingController, null, 38), statusAudioRecordingController.A04);
        this.A04.A01();
    }

    public final void A04() {
        this.A01 = true;
        if (!this.A03.A01()) {
            this.A07.G1D(EnumC4074MAu.MIC_UNAVAILABLE);
            return;
        }
        this.A04.A03();
        StatusAudioRecordingController statusAudioRecordingController = this.A05;
        1G9.A07(new NIC(statusAudioRecordingController, null, 37), statusAudioRecordingController.A04);
    }

    public void onCleared() {
        String str;
        Object objG1B = this.A06.G1B();
        if (objG1B instanceof 1xV) {
            objG1B = null;
        }
        StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = (StatusElementModel$StatusAudioElementModel) objG1B;
        if (statusElementModel$StatusAudioElementModel != null && (str = statusElementModel$StatusAudioElementModel.A03) != null) {
            NHX.A00(this, str, 1EX.A08(), 17);
        }
        StatusAudioRecordingController statusAudioRecordingController = this.A05;
        1G9.A07(new NIC(statusAudioRecordingController, null, 36), statusAudioRecordingController.A04);
        this.A04.A03();
        this.A03.A00();
    }
}
