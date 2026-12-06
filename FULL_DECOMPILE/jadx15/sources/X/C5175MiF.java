package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MiF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5175MiF {
    public 4So A00;
    public MetaAILoggingParams A01;
    public MCN A02;
    public C5164Mi3 A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public Function0 A0D;
    public Function1 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public /* synthetic */ C5175MiF(4So r26, MCN mcn, C5164Mi3 c5164Mi3, String str, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2, boolean z3) {
        String str6 = str;
        String str7 = str2;
        String str8 = str3;
        String str9 = str5;
        boolean z4 = z;
        String strA0f = 18l.A0f();
        String strA0f2 = 18l.A0f();
        str6 = (i & 4) != 0 ? null : str6;
        z4 = (i & 16) != 0 ? true : z4;
        str7 = (i & 32) != 0 ? null : str7;
        str8 = (i & 64) != 0 ? null : str8;
        str9 = (i & 512) != 0 ? null : str9;
        boolean zA1P = Dhg.A1P(i & 2048, z2);
        MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC4229MHe.TASK__BOTTOM_SHEET, r26, null, strA0f2, strA0f, null, mcn.toString(), null, null, null, null, null, null, null);
        boolean zA1P2 = Dhg.A1P(i & 524288, z3);
        this.A05 = strA0f;
        this.A04 = strA0f2;
        this.A0C = str6;
        this.A0A = null;
        this.A0F = z4;
        this.A07 = str7;
        this.A06 = str8;
        this.A09 = str4;
        this.A00 = r26;
        this.A0B = str9;
        this.A03 = c5164Mi3;
        this.A0I = zA1P;
        this.A0G = false;
        this.A02 = mcn;
        this.A01 = metaAILoggingParams;
        this.A0E = null;
        this.A0D = null;
        this.A0J = false;
        this.A08 = null;
        this.A0H = zA1P2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static EnumC4236MHl A00(C5030Mfh c5030Mfh) {
        switch (c5030Mfh.A02.A02.ordinal()) {
            case 0:
                return EnumC4236MHl.ENTITY_LINK;
            case TonePalette.NEUTRAL /* 1 */:
                return EnumC4236MHl.LONG_PRESS_MENU;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return EnumC4236MHl.THREAD_INFO;
            case 3:
                return EnumC4236MHl.MUSTACHE_TEXT;
            case 4:
                return EnumC4236MHl.XMA;
            case 5:
            default:
                return EnumC4236MHl.UNREAD_DIVIDER;
            case 6:
                return EnumC4236MHl.FEED_DEEP_DIVE;
            case 7:
                return EnumC4236MHl.ADMIN_TEXT;
            case 8:
                return EnumC4236MHl.THREAD_DETERMINISTIC;
        }
    }

    public final String A01() {
        if (this.A0F) {
            return this.A0G ? "656175869434325" : 18j.A00(77);
        }
        return this.A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5175MiF) {
                C5175MiF c5175MiF = (C5175MiF) obj;
                if (!csz.areEqual(this.A05, c5175MiF.A05) || !csz.areEqual(this.A04, c5175MiF.A04) || !csz.areEqual(this.A0C, c5175MiF.A0C) || !csz.areEqual(this.A0A, c5175MiF.A0A) || this.A0F != c5175MiF.A0F || !csz.areEqual(this.A07, c5175MiF.A07) || !csz.areEqual(this.A06, c5175MiF.A06) || !csz.areEqual(this.A09, c5175MiF.A09) || this.A00 != c5175MiF.A00 || !csz.areEqual(this.A0B, c5175MiF.A0B) || !csz.areEqual(this.A03, c5175MiF.A03) || this.A0I != c5175MiF.A0I || this.A0G != c5175MiF.A0G || this.A02 != c5175MiF.A02 || !csz.areEqual(this.A01, c5175MiF.A01) || !csz.areEqual(this.A0E, c5175MiF.A0E) || !csz.areEqual(this.A0D, c5175MiF.A0D) || this.A0J != c5175MiF.A0J || !csz.areEqual(this.A08, c5175MiF.A08) || this.A0H != c5175MiF.A0H) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0H, (2n6.A03(this.A0J, (((002.A05(this.A01, 002.A05(this.A02, 2n6.A03(this.A0G, 2n6.A03(this.A0I, 002.A05(this.A03, (((002.A06(this.A09, (((2n6.A03(this.A0F, (((002.A06(this.A04, 18k.A0A(this.A05)) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A00)) * 31) + 18o.A03(this.A0B)) * 31))))) + 002.A04(this.A0E)) * 31) + 002.A04(this.A0D)) * 31) + 4HW.A07(this.A08)) * 31);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A04;
        String str3 = this.A0C;
        String str4 = this.A0A;
        boolean z = this.A0F;
        String str5 = this.A07;
        String str6 = this.A06;
        String str7 = this.A09;
        4So r13 = this.A00;
        String str8 = this.A0B;
        C5164Mi3 c5164Mi3 = this.A03;
        boolean z2 = this.A0I;
        boolean z3 = this.A0G;
        MCN mcn = this.A02;
        MetaAILoggingParams metaAILoggingParams = this.A01;
        Function1 function1 = this.A0E;
        Function0 function0 = this.A0D;
        boolean z4 = this.A0J;
        String str9 = this.A08;
        boolean z5 = this.A0H;
        StringBuilder sbA0w = 001.A0w("MetaAITaskParams(creationSessionId=", str);
        sbA0w.append(", bottomSheetSessionId=");
        sbA0w.append(str2);
        sbA0w.append(", taskId=");
        sbA0w.append(str3);
        sbA0w.append(18j.A00(521));
        sbA0w.append(str4);
        sbA0w.append(", forceMetaAIThreadId=");
        sbA0w.append(z);
        sbA0w.append(7Bq.A00(8));
        sbA0w.append(str5);
        sbA0w.append(", message=");
        sbA0w.append(str6);
        sbA0w.append(", nonMetaAiThreadId=");
        sbA0w.append(str7);
        sbA0w.append(", threadType=");
        sbA0w.append(r13);
        sbA0w.append(", prepopulatedMessage=");
        sbA0w.append(str8);
        sbA0w.append(", uiConfig=");
        sbA0w.append(c5164Mi3);
        AbstractC1604L6x.A1V(sbA0w, z2);
        sbA0w.append(", igMetaAIThread=");
        sbA0w.append(z3);
        AbstractC1604L6x.A12(mcn, metaAILoggingParams, ", entryPoint=", sbA0w);
        sbA0w.append(", taskCreationSuccessCallback=");
        sbA0w.append(function1);
        sbA0w.append(", taskCreationFailureCallback=");
        sbA0w.append(function0);
        sbA0w.append(", isViewOnly=");
        sbA0w.append(z4);
        sbA0w.append(", metaAiThreadId=");
        sbA0w.append(str9);
        return 7Bt.A0w(", isBotThread=", sbA0w, z5);
    }
}
