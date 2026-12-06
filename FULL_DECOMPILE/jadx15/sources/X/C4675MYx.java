package X;

import android.os.SystemClock;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.state.gen.State;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MYx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4675MYx {
    public long A00;
    public 37n A01;
    public Be5 A02;
    public String A03;
    public Yoq A04;
    public Fuk A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public int A09;

    /* JADX WARN: Code duplicated, block: B:101:0x0152 A[PHI: r16
      0x0152: PHI (r16v5 boolean) = (r16v1 boolean), (r16v6 boolean) binds: [B:26:0x0056, B:24:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x0159 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:87:0x012a  */
    /* JADX WARN: Code duplicated, block: B:88:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0142  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0070, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0094, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00ba, please report this as an issue */
    public static final void A00(C4675MYx c4675MYx, 4IG r16) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        EndedModel endedModel;
        boolean z8;
        EndedModel endedModel2;
        Integer numValueOf;
        String str;
        EndedModel endedModel3;
        boolean z9;
        Object value;
        C2549LeX c2549LeX;
        int iIntValue;
        State state = (State) r16.A00(State.class);
        Integer numValueOf2 = state != null ? Integer.valueOf(state.callState) : null;
        AudioModel audioModel = (AudioModel) r16.A00(AudioModel.class);
        if (!(audioModel != null ? audioModel.audioBufferingStarted : false)) {
            z = c4675MYx.A06;
        }
        c4675MYx.A06 = z;
        CallModel callModel = (CallModel) r16.A00(CallModel.class);
        int i = callModel != null ? callModel.inCallState : 0;
        Yoq yoq = c4675MYx.A04;
        if (!(yoq.getValue() instanceof 1xe) || numValueOf2 == null || numValueOf2.intValue() != 2 || c4675MYx.A09 != 7) {
            z2 = false;
            if (numValueOf2 == null) {
                iIntValue = numValueOf2.intValue();
                if (iIntValue != 4 || iIntValue == 0) {
                    z3 = true;
                }
            }
            if (yoq.getValue() instanceof 1xg) {
                z5 = z4;
            }
            if (!(yoq.getValue() instanceof 1xh) && numValueOf2 != null && numValueOf2.intValue() == 2 && c4675MYx.A09 == 5) {
                z6 = i == 7;
            }
            if (!(yoq.getValue() instanceof C2549LeX)) {
                z7 = z3;
            }
            if (c4675MYx.A00 == -1 && z4 && !(yoq.getValue() instanceof C2549LeX)) {
                c4675MYx.A00 = SystemClock.uptimeMillis();
            }
            endedModel = (EndedModel) r16.A00(EndedModel.class);
            if (endedModel != null) {
                z8 = endedModel.reason == 7;
            }
            endedModel2 = (EndedModel) r16.A00(EndedModel.class);
            if (endedModel2 != null) {
                numValueOf = Integer.valueOf(endedModel2.reason);
            } else {
                numValueOf = null;
            }
            EndedModel endedModel4 = (EndedModel) r16.A00(EndedModel.class);
            str = endedModel4 != null ? endedModel4.subReason : null;
            endedModel3 = (EndedModel) r16.A00(EndedModel.class);
            if (endedModel3 == null && endedModel3.reason == 1 && str != null) {
                z9 = QJX.A1K(str, "devxagent", true);
            }
            if (!z7) {
                if (!z5 || z6) {
                    long j = c4675MYx.A00;
                    C2549LeX c2549LeX2 = new 1xe();
                    ((1xe) c2549LeX2).A00 = j;
                    c2549LeX = c2549LeX2;
                } else {
                    value = z2 ? 1xh.A00 : yoq.getValue();
                }
                if (!csz.areEqual(yoq.getValue(), value)) {
                    4de.A00.A02("SessionConnectionStateProvider", 002.A0N("Updating state to ", value));
                }
                yoq.Fpa(value);
                c4675MYx.A09 = i;
            }
            boolean zEquals = "bot_switch_failed".equals(str);
            C2549LeX c2549LeX3 = new C2549LeX();
            c2549LeX3.A02 = z8;
            c2549LeX3.A03 = z9;
            c2549LeX3.A04 = zEquals;
            c2549LeX3.A00 = numValueOf;
            c2549LeX3.A01 = str;
            c2549LeX = c2549LeX3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            value = c2549LeX;
            if (!csz.areEqual(yoq.getValue(), value)) {
                4de.A00.A02("SessionConnectionStateProvider", 002.A0N("Updating state to ", value));
            }
            yoq.Fpa(value);
            c4675MYx.A09 = i;
        }
        z2 = true;
        if (i != 5) {
            z2 = false;
            if (numValueOf2 == null) {
                iIntValue = numValueOf2.intValue();
                if (iIntValue != 4) {
                }
                z3 = true;
            }
            if (yoq.getValue() instanceof 1xg) {
                if (z4) {
                }
            }
            if (!(yoq.getValue() instanceof 1xh)) {
            }
            if (!(yoq.getValue() instanceof C2549LeX)) {
                if (z3) {
                }
            }
            if (c4675MYx.A00 == -1) {
                c4675MYx.A00 = SystemClock.uptimeMillis();
            }
            endedModel = (EndedModel) r16.A00(EndedModel.class);
            if (endedModel != null) {
                if (endedModel.reason == 7) {
                }
            }
            endedModel2 = (EndedModel) r16.A00(EndedModel.class);
            if (endedModel2 != null) {
                numValueOf = Integer.valueOf(endedModel2.reason);
            } else {
                numValueOf = null;
            }
            EndedModel endedModel5 = (EndedModel) r16.A00(EndedModel.class);
            if (endedModel5 != null) {
            }
            endedModel3 = (EndedModel) r16.A00(EndedModel.class);
            if (endedModel3 == null) {
            }
            if (!z7) {
                boolean zEquals2 = "bot_switch_failed".equals(str);
                C2549LeX c2549LeX4 = new C2549LeX();
                c2549LeX4.A02 = z8;
                c2549LeX4.A03 = z9;
                c2549LeX4.A04 = zEquals2;
                c2549LeX4.A00 = numValueOf;
                c2549LeX4.A01 = str;
                c2549LeX = c2549LeX4;
            } else {
                if (z5) {
                }
                long j2 = c4675MYx.A00;
                C2549LeX c2549LeX5 = new 1xe();
                ((1xe) c2549LeX5).A00 = j2;
                c2549LeX = c2549LeX5;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            value = c2549LeX;
            if (!csz.areEqual(yoq.getValue(), value)) {
                4de.A00.A02("SessionConnectionStateProvider", 002.A0N("Updating state to ", value));
            }
            yoq.Fpa(value);
            c4675MYx.A09 = i;
        }
        iIntValue = numValueOf2.intValue();
        if (iIntValue != 4) {
        }
        z3 = true;
        if (yoq.getValue() instanceof 1xg) {
            if (z4) {
            }
        }
        if (!(yoq.getValue() instanceof 1xh)) {
        }
        if (!(yoq.getValue() instanceof C2549LeX)) {
            if (z3) {
            }
        }
        if (c4675MYx.A00 == -1) {
            c4675MYx.A00 = SystemClock.uptimeMillis();
        }
        endedModel = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel != null) {
            if (endedModel.reason == 7) {
            }
        }
        endedModel2 = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel2 != null) {
            numValueOf = Integer.valueOf(endedModel2.reason);
        } else {
            numValueOf = null;
        }
        EndedModel endedModel6 = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel6 != null) {
        }
        endedModel3 = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel3 == null) {
        }
        if (!z7) {
            boolean zEquals3 = "bot_switch_failed".equals(str);
            C2549LeX c2549LeX6 = new C2549LeX();
            c2549LeX6.A02 = z8;
            c2549LeX6.A03 = z9;
            c2549LeX6.A04 = zEquals3;
            c2549LeX6.A00 = numValueOf;
            c2549LeX6.A01 = str;
            c2549LeX = c2549LeX6;
        } else {
            if (z5) {
            }
            long j3 = c4675MYx.A00;
            C2549LeX c2549LeX7 = new 1xe();
            ((1xe) c2549LeX7).A00 = j3;
            c2549LeX = c2549LeX7;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        value = c2549LeX;
        if (!csz.areEqual(yoq.getValue(), value)) {
            4de.A00.A02("SessionConnectionStateProvider", 002.A0N("Updating state to ", value));
        }
        yoq.Fpa(value);
        c4675MYx.A09 = i;
        z3 = false;
        z4 = !c4675MYx.A08 ? !c4675MYx.A07 ? i == 7 : c4675MYx.A06 : !(numValueOf2 != null && numValueOf2.intValue() == 2 && i == 7);
        if (yoq.getValue() instanceof 1xg) {
            if (z4) {
            }
        }
        if (!(yoq.getValue() instanceof 1xh)) {
        }
        if (!(yoq.getValue() instanceof C2549LeX)) {
            if (z3) {
            }
        }
        if (c4675MYx.A00 == -1) {
            c4675MYx.A00 = SystemClock.uptimeMillis();
        }
        endedModel = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel != null) {
            if (endedModel.reason == 7) {
            }
        }
        endedModel2 = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel2 != null) {
            numValueOf = Integer.valueOf(endedModel2.reason);
        } else {
            numValueOf = null;
        }
        EndedModel endedModel7 = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel7 != null) {
        }
        endedModel3 = (EndedModel) r16.A00(EndedModel.class);
        if (endedModel3 == null) {
        }
        if (!z7) {
            boolean zEquals4 = "bot_switch_failed".equals(str);
            C2549LeX c2549LeX8 = new C2549LeX();
            c2549LeX8.A02 = z8;
            c2549LeX8.A03 = z9;
            c2549LeX8.A04 = zEquals4;
            c2549LeX8.A00 = numValueOf;
            c2549LeX8.A01 = str;
            c2549LeX = c2549LeX8;
        } else {
            if (z5) {
            }
            long j4 = c4675MYx.A00;
            C2549LeX c2549LeX9 = new 1xe();
            ((1xe) c2549LeX9).A00 = j4;
            c2549LeX = c2549LeX9;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        value = c2549LeX;
        if (!csz.areEqual(yoq.getValue(), value)) {
            4de.A00.A02("SessionConnectionStateProvider", 002.A0N("Updating state to ", value));
        }
        yoq.Fpa(value);
        c4675MYx.A09 = i;
    }
}
