package X;

import android.content.res.ColorStateList;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NPo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6643NPo extends Vuw implements 1X4 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6643NPo(Object obj, Object obj2, int i) {
        super(5);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        float f;
        Object obj6;
        switch (this.$t) {
            case 0:
                boolean zA1V = 001.A1V(obj2);
                ((Number) obj3).longValue();
                HqD.A1O(obj4, obj5);
                if (zA1V && (obj6 = this.A00) != null) {
                    ((WYv) this.A01).A0D.invoke(obj6);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                boolean zA1V2 = 001.A1V(obj);
                boolean zA1V3 = 001.A1V(obj2);
                ((Number) obj3).longValue();
                HqD.A1O(obj4, obj5);
                2Vu r3 = (2Vu) this.A01;
                if (4HX.A1X(r3)) {
                    try {
                        ((62i) this.A00).A02(0, 0);
                    } catch (Exception e) {
                        StringBuilder sbA0t = 001.A0t(e, "Exception on scrolling to top: ");
                        sbA0t.append(", isDataChange:");
                        sbA0t.append(zA1V2);
                        0sS.A0G("HighlightsTabComponent", 18n.A0Y(", isMounted:", sbA0t, zA1V3));
                    }
                }
                r3.A01();
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1Rt r13 = (1Rt) obj;
                1PX r11 = (1PX) obj2;
                1PX r12 = (1PX) obj3;
                Function0 function0 = (Function0) obj4;
                int iA0C = Dhh.A0C(obj5, r13);
                C3188Lp2 c3188Lp2 = (C3188Lp2) this.A01;
                FbUserSession fbUserSession = c3188Lp2.A06;
                FvK fvK = c3188Lp2.A08;
                77w r15 = c3188Lp2.A0A;
                boolean zDy0 = r15 != null ? r15.Dy0() : true;
                int i = c3188Lp2.A02;
                if (i == 0) {
                    i = 2132023450;
                }
                String str = c3188Lp2.A0D;
                ColorStateList colorStateList = c3188Lp2.A04;
                ColorStateList colorStateList2 = c3188Lp2.A05;
                fum fumVar = c3188Lp2.A0H;
                boolean z = c3188Lp2.A0K;
                if (!z) {
                    f = c3188Lp2.A0J ? 40.0f : 48.0f;
                }
                return new GZl(colorStateList, colorStateList2, fbUserSession, r11, r12, r13, fvK, r15, false, str, function0, C1612L7f.A03(this.A00, 10), fumVar, f, i, iA0C, 768, zDy0, false, z);
            case 3:
                ((Number) obj3).longValue();
                HqD.A1O(obj4, obj5);
                if (AbstractC1602L6v.A1Z(this.A00)) {
                    ((MZZ) this.A01).A00((short) 2);
                }
                break;
            default:
                HqD.A1O(obj, obj2);
                Dhg.A1I(obj3);
                int iA00 = 001.A00(obj4);
                Dhg.A1I(obj5);
                C3062Ln0 c3062Ln0 = (C3062Ln0) this.A01;
                if (iA00 >= 0) {
                    Fv3.A1Z(c3062Ln0.A06, iA00);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
