package X;

import android.content.Context;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.presence.status.data.activity.model.StatusActivityModel;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import com.facebook.rsys.state.gen.State;
import com.google.common.collect.ImmutableList;
import com.meta.arenafoa.models.ArenaFriendPosition;
import com.meta.arenafoa.takes.model.ArenaTake;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L82 extends Vuw implements Function1 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L82(int i) {
        super(1);
        this.$t = i;
    }

    public static Unit A00(Object obj) {
        MX6 mx6 = (MX6) obj;
        csz.A0n(mx6);
        mx6.A00 = T1k.A03;
        return Unit.INSTANCE;
    }

    public static L82 A01(int i) {
        return new L82(i);
    }

    @NeverInline
    public static void A02(2Vu r1, int i) {
        r1.A04(new L82(i));
    }

    public static void A03(2mN r5) {
        61W r4 = 2ae.A00;
        r5.A04(r4);
        r5.A01(0.0f);
        ((3DM) r5).A02 = new 2mZ(new AccelerateInterpolator(), 500);
        r5.A04(r4);
        r5.A02(0.0f);
        ((3DM) r5).A02 = new 2mZ(new DecelerateInterpolator(), 500);
    }

    public static void A04(MmD mmD, int i) {
        mmD.A0O(new L82(i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        Integer num;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        switch (this.$t) {
            case 0:
            case 71:
            case 72:
            case 74:
            case 76:
                return Fv3.A0t(001.A1V(obj));
            case TonePalette.NEUTRAL /* 1 */:
                4go r6 = (4go) obj;
                csz.A0n(r6);
                r6.A0C = true;
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 20:
            case 22:
            case 23:
            case 55:
            case 59:
            case 60:
            case 70:
            case 79:
            case 97:
            case 99:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 139:
            case 165:
                return Unit.INSTANCE;
            case 7:
                int iA07 = 7Br.A07((EnumC4070MAp) obj, 0);
                if (iA07 == 0) {
                    num = 0Rv.A00;
                } else {
                    if (iA07 != 1) {
                        throw 18k.A1A();
                    }
                    num = 0Rv.A01;
                }
                return Xbk.A00(num, "moods_note", true);
            case 8:
            case 13:
            case 25:
            case 26:
            case 37:
            case 98:
            case 105:
            case 147:
            case 169:
                return 001.A0L();
            case 11:
                csz.A0n(obj);
                return obj;
            case 12:
            case 114:
            case 115:
            case 145:
            case 146:
            case 150:
            case 152:
                return null;
            case 19:
                StatusActivityModel statusActivityModel = (StatusActivityModel) obj;
                csz.A0n(statusActivityModel);
                return statusActivityModel.A02;
            case 21:
            case 24:
            case 36:
            case 65:
            case 83:
            case 94:
            case 95:
            case 103:
            case 121:
            case 122:
            case 143:
            case 148:
            case 149:
            case 168:
                return 001.A0M();
            case 27:
                4go r7 = (4go) obj;
                csz.A0n(r7);
                r7.A0C = true;
                r7.A0A = true;
                return Unit.INSTANCE;
            case 28:
                4go r8 = (4go) obj;
                csz.A0n(r8);
                r8.A0C = true;
                return Unit.INSTANCE;
            case 29:
                Throwable th = (Throwable) obj;
                csz.A0n(th);
                Throwable cause = th.getCause();
                if (cause == null || cause == th) {
                    return null;
                }
                return cause;
            case 30:
                ((Number) obj).floatValue();
                return Unit.INSTANCE;
            case 31:
            case 57:
            case 77:
            case 78:
                return AbstractC1600L6t.A0x(001.A00(obj));
            case 32:
            case 41:
            case 80:
            case 81:
            case 82:
                return Dhj.A0i(Byte.valueOf(((Number) obj).byteValue()));
            case 33:
            case 35:
                return EnumC4075MAv.EXPANDED;
            case 34:
                return EnumC4075MAv.COLLAPSED;
            case 38:
                1RE r4 = AbstractC1601L6u.A0j(obj);
                Unit unit = Unit.INSTANCE;
                r4.A03(new L7C(1), new Object[]{unit});
                return unit;
            case 39:
                C0S c0s = (C0S) obj;
                csz.A0n(c0s);
                NQ1 nq1 = new 19T() { // from class: X.NQ1
                    public Object get(Object obj2) {
                        return Integer.valueOf(((State) obj2).callState);
                    }
                };
                02k.A05("SubscriptionInitializerV3.selectProperty", -1468849419);
                try {
                    02k.A05("SubscriptionInitializerV3.selectProperty", 2057205858);
                    try {
                        AbstractC1603L6w.A1O(c0s, AbstractC1603L6w.A0l(c0s.A02, State.class), nq1, null);
                        02k.A00(1620220025);
                        int i6 = -919972863;
                        return Unit.INSTANCE;
                    } finally {
                        02k.A00(25000223);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 1235612080;
                    break;
                }
                break;
            case 40:
                4IG r9 = (4IG) obj;
                csz.A0n(r9);
                State state = (State) r9.A00(State.class);
                return Boolean.valueOf(state != null && ((i2 = state.callState) == 4 || i2 == 0));
            case 42:
                Context context = (Context) obj;
                csz.A0n(context);
                return AbstractC1602L6v.A12(context);
            case 43:
                C0S c0s2 = (C0S) obj;
                csz.A0n(c0s2);
                NQ6 nq6 = new 19T() { // from class: X.NQ6
                    public Object get(Object obj2) {
                        return Integer.valueOf(((State) obj2).callState);
                    }
                };
                02k.A05("SubscriptionInitializerV3.selectProperty", 1700066710);
                try {
                    02k.A05("SubscriptionInitializerV3.selectProperty", -1515276624);
                    try {
                        AbstractC1603L6w.A1O(c0s2, AbstractC1603L6w.A0l(c0s2.A02, State.class), nq6, null);
                        02k.A00(-2142870348);
                        int i7 = -647768832;
                        return Unit.INSTANCE;
                    } finally {
                        02k.A00(605420656);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i = 488702233;
                    break;
                }
                break;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                4IG r10 = (4IG) obj;
                csz.A0n(r10);
                State state2 = (State) r10.A00(State.class);
                return Boolean.valueOf(state2 != null && ((i3 = state2.callState) == 4 || i3 == 0));
            case 45:
                C0S c0s3 = (C0S) obj;
                csz.A0n(c0s3);
                String strA00 = ANQ.A00(219);
                02k.A05(strA00, -1439563368);
                try {
                    02k.A05(strA00, -1354057586);
                    try {
                        c0s3.A03.put(State.class, (Object) null);
                        02k.A00(-659033003);
                        int i8 = -1217614290;
                        return Unit.INSTANCE;
                    } finally {
                        02k.A00(-746500143);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = 1528097347;
                    break;
                }
                break;
            case 46:
                C0S c0s4 = (C0S) obj;
                csz.A0n(c0s4);
                String strA01 = ANQ.A00(219);
                02k.A05(strA01, -574513590);
                try {
                    02k.A05(strA01, -1357267842);
                    try {
                        c0s4.A03.put(State.class, (Object) null);
                        02k.A00(-144082882);
                        int i9 = 1229613744;
                        return Unit.INSTANCE;
                    } finally {
                        02k.A00(-1046864232);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i = -1538492053;
                    break;
                }
                break;
            case 47:
                4IG r11 = (4IG) obj;
                csz.A0n(r11);
                State state3 = (State) r11.A00(State.class);
                return Boolean.valueOf(state3 != null && ((i4 = state3.callState) == 4 || i4 == 0));
            case 48:
                Throwable th6 = (Throwable) obj;
                if (th6 != null) {
                    4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Opt-in session termination failed", th6);
                }
                return Unit.INSTANCE;
            case 49:
                C0S c0s5 = (C0S) obj;
                csz.A0n(c0s5);
                NQ7 nq7 = new 19T() { // from class: X.NQ7
                    public Object get(Object obj2) {
                        return Integer.valueOf(((CallModel) obj2).inCallState);
                    }
                };
                02k.A05("SubscriptionInitializerV3.selectProperty", 2139259710);
                try {
                    02k.A05("SubscriptionInitializerV3.selectProperty", -780763996);
                    try {
                        AbstractC1603L6w.A1O(c0s5, AbstractC1603L6w.A0l(c0s5.A02, CallModel.class), nq7, null);
                        02k.A00(-1982401839);
                        int i10 = 953137000;
                        return Unit.INSTANCE;
                    } finally {
                        02k.A00(-2077760318);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    i = 776217255;
                    break;
                }
                break;
            case 50:
                4IG r12 = (4IG) obj;
                csz.A0n(r12);
                CallModel callModel = (CallModel) r12.A00(CallModel.class);
                boolean z = false;
                if (callModel != null && callModel.inCallState >= 5) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 51:
                C0S c0s6 = (C0S) obj;
                csz.A0n(c0s6);
                NQ8 nq8 = new 19T() { // from class: X.NQ8
                    {
                        ANQ.A00(9);
                    }

                    public Object get(Object obj2) {
                        return ((CallModel) obj2).remoteParticipants;
                    }
                };
                02k.A05("SubscriptionInitializerV3.selectProperty", -1455656415);
                try {
                    02k.A05("SubscriptionInitializerV3.selectProperty", 1947771470);
                    try {
                        AbstractC1603L6w.A1O(c0s6, AbstractC1603L6w.A0l(c0s6.A02, CallModel.class), nq8, null);
                        02k.A00(-1152715074);
                        int i11 = -1521771642;
                        return Unit.INSTANCE;
                    } finally {
                        02k.A00(2005465211);
                    }
                } catch (Throwable th8) {
                    th = th8;
                    i = -803286807;
                    break;
                }
                break;
            case 52:
                Db7 db7 = (Db7) obj;
                csz.A0n(db7);
                db7.B09().removeWhenEnded();
                return Unit.INSTANCE;
            case 53:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b = AbstractC1603L6w.A0b(obj);
                if (metaAiVoiceStateApiA0b != null) {
                    metaAiVoiceStateApiA0b.sendUserMicrophoneUnmuted();
                }
                return Unit.INSTANCE;
            case 54:
                String str = (String) obj;
                csz.A0q(str, 0);
                boolean z2 = false;
                State state4 = (State) ((4IG) 4IE.A02(str).getState()).A00(State.class);
                if (state4 != null && ((i5 = state4.callState) == 1 || i5 == 2 || i5 == 3)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 56:
                GD7 gd7 = (GD7) obj;
                csz.A0n(gd7);
                return gd7.A05.name();
            case 58:
                3kH r13 = (3kH) obj;
                csz.A0n(r13);
                r13.A01(C3491Ltv.A0N);
                return Unit.INSTANCE;
            case 61:
                csz.A0n(obj);
                return obj;
            case 62:
                return Dhj.A0i(Integer.valueOf(((Number) obj).byteValue() & 255));
            case 63:
                C2393LbG c2393LbG = (C2393LbG) obj;
                csz.A0n(c2393LbG);
                return Fv3.A0t(c2393LbG.A01.A05);
            case 64:
                C2393LbG c2393LbG2 = (C2393LbG) obj;
                csz.A0n(c2393LbG2);
                return c2393LbG2.A01.A03;
            case 66:
                C2393LbG c2393LbG3 = (C2393LbG) obj;
                csz.A0n(c2393LbG3);
                return c2393LbG3.A01.A02;
            case 67:
            case 68:
                return Boolean.valueOf(true != 001.A1V(obj));
            case 69:
                Throwable th9 = (Throwable) obj;
                csz.A0n(th9);
                return th9.getCause();
            case 73:
                ArenaTake arenaTake = (ArenaTake) obj;
                csz.A0n(arenaTake);
                return 0SF.A0b("take_", arenaTake.A0T);
            case 75:
                ArenaFriendPosition arenaFriendPosition = (ArenaFriendPosition) obj;
                csz.A0n(arenaFriendPosition);
                return 02y.A00(arenaFriendPosition.A06, arenaFriendPosition.A04);
            case 84:
                C5289Mld c5289Mld = (C5289Mld) obj;
                csz.A0n(c5289Mld);
                return C5289Mld.A01(c5289Mld);
            case 85:
                MQG mqg = (MQG) obj;
                csz.A0n(mqg);
                return mqg.A07;
            case 86:
                MQG mqg2 = (MQG) obj;
                csz.A0n(mqg2);
                return mqg2.A07;
            case 87:
                MQG mqg3 = (MQG) obj;
                csz.A0n(mqg3);
                return mqg3.A07;
            case 88:
                MOA moa = (MOA) obj;
                csz.A0n(moa);
                return moa.A00;
            case 89:
                C5289Mld c5289Mld2 = (C5289Mld) obj;
                csz.A0n(c5289Mld2);
                return C5289Mld.A01(c5289Mld2);
            case 90:
                MQG mqg4 = (MQG) obj;
                csz.A0n(mqg4);
                return mqg4.A07;
            case 91:
                MOA moa2 = (MOA) obj;
                csz.A0n(moa2);
                return moa2.A00;
            case 92:
                M4P m4p = (M4P) obj;
                csz.A0n(m4p);
                return m4p.A05;
            case 93:
                M4O m4o = (M4O) obj;
                csz.A0n(m4o);
                return m4o.A05;
            case 96:
                MYH myh = (MYH) obj;
                csz.A0n(myh);
                return 0SF.A1R(myh.A00, "_", myh.A02);
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
            case 101:
            case 156:
            case 161:
                1Rt r14 = (1Rt) obj;
                csz.A0q(r14, 0);
                return new C3291Lqh(r14, C6214N6s.A00, false);
            case 102:
                MYH myh2 = (MYH) obj;
                csz.A0n(myh2);
                return myh2.A00;
            case 104:
                MYH myh3 = (MYH) obj;
                csz.A0n(myh3);
                return 0SF.A1R(myh3.A00, "_", myh3.A02);
            case 106:
                M4P m4p2 = (M4P) obj;
                csz.A0n(m4p2);
                return m4p2.A05;
            case 112:
                csz.A0n(obj);
                return Integer.valueOf(obj.equals("<pause>") ? 1 : 0);
            case 113:
                1RE r15 = (1RE) obj;
                csz.A0q(r15, 0);
                NPT.A02(r15, Arrays.copyOf(new Object[0], 0), 29);
                return Unit.INSTANCE;
            case 116:
                L76 l76 = (L76) obj;
                csz.A0n(l76);
                return 4HW.A16(l76.A00, "content");
            case 117:
                L76 l77 = (L76) obj;
                csz.A0n(l77);
                return 4HW.A16(l77.A00, "content");
            case 118:
                int iA00 = 001.A00(obj);
                return (iA00 < 0 || iA00 >= 26) ? String.valueOf(iA00 + 1) : String.valueOf((char) (iA00 + 65));
            case 119:
                L76 l78 = (L76) obj;
                csz.A0n(l78);
                ImmutableList immutableListA08 = new LM0(l78.A00).A08("cells");
                if (immutableListA08 == null) {
                    immutableListA08 = ImmutableList.of();
                }
                return 39B.A01("\t", immutableListA08);
            case 120:
                B1W b1w = (B1W) obj;
                csz.A0n(b1w);
                return b1w.A01().get(1);
            case 132:
                return A00(obj);
            case 133:
                return A00(obj);
            case 134:
                return A00(obj);
            case 135:
                return A00(obj);
            case 136:
                return A00(obj);
            case 137:
                return A00(obj);
            case 138:
            case 163:
            case 164:
                return AbstractC1600L6t.A0P();
            case 140:
                AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl);
                return 18n.A0Y("_", AbstractC1601L6u.A13(abstractC4684MZl.A00), abstractC4684MZl.A01);
            case 141:
                2mN r0 = 1QY.A07("keyboard_up_visibility");
                A03(r0);
                return r0;
            case 142:
                2mN r1 = 1QY.A07("keyboard_down_visibility");
                A03(r1);
                return r1;
            case 144:
                return 8Ub.A00();
            case 151:
                AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl2);
                return 18n.A0Y("_", AbstractC1601L6u.A13(abstractC4684MZl2.A00), abstractC4684MZl2.A01);
            case 153:
                2mN r2 = 1QY.A07("suggestions_search_visibility");
                A03(r2);
                return r2;
            case 154:
                2mN r3 = 1QY.A07(Fv2.A00(145));
                A03(r3);
                return r3;
            case 155:
                2mN r5 = 1QY.A07("results_visibility");
                61W r16 = 2ae.A00;
                float fA01 = Fv6.A01(r5, r16);
                Fv3.A1F(new AccelerateInterpolator(), r5, 200);
                r5.A04(r16);
                r5.A02(fA01);
                Fv3.A1F(new DecelerateInterpolator(), r5, 200);
                return r5;
            case 157:
                1xS r17 = (1xS) obj;
                csz.A0n(r17);
                MKX mkx = (MKX) r17.A01;
                return 18n.A0Y("_", AbstractC1601L6u.A13(mkx.A00), mkx.A01);
            case 158:
                1xS r18 = (1xS) obj;
                csz.A0n(r18);
                return ((C5160Mhz) r18.A01).A06;
            case 159:
                1xS r19 = (1xS) obj;
                csz.A0n(r19);
                MKX mkx2 = (MKX) r19.A01;
                return 18n.A0Y("_", AbstractC1601L6u.A13(mkx2.A00), mkx2.A01);
            case 160:
                1xS r20 = (1xS) obj;
                csz.A0n(r20);
                return ((C5160Mhz) r20.A01).A06;
            case 162:
                MX6 mx6 = (MX6) obj;
                csz.A0n(mx6);
                mx6.A00 = T1k.A04;
                return Unit.INSTANCE;
            case 166:
                C4807Mbz c4807Mbz = (C4807Mbz) obj;
                csz.A0n(c4807Mbz);
                return c4807Mbz.A04;
            case 167:
                csz.A0n(obj);
                return obj;
            default:
                return null;
        }
        02k.A00(i);
        throw th;
    }
}
