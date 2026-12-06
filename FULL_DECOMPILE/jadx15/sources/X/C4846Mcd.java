package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;
import java.util.List;

/* JADX INFO: renamed from: X.Mcd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4846Mcd {
    public int A00;
    public MetaAILoggingParams A01;
    public C4437MPm A02;
    public C4722Maa A03;
    public C4788Mbf A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public List A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    public static void A00(072 r2, InterfaceC6719NSn interfaceC6719NSn, C4846Mcd c4846Mcd, Object obj) {
        072.A00(r2, obj, "request_id");
        String str = c4846Mcd.A0A;
        csz.A0n(str);
        072.A00(r2, str, "surface_session_id");
        String strA02 = WriteWithAINetworkService.A02(c4846Mcd.A05);
        csz.A0n(strA02);
        072.A00(r2, strA02, "target_surface");
        072.A00(r2, interfaceC6719NSn.DFP(), "user_selected_prompt");
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4846Mcd) {
                C4846Mcd c4846Mcd = (C4846Mcd) obj;
                if (!csz.areEqual(this.A0A, c4846Mcd.A0A) || !csz.areEqual(this.A06, c4846Mcd.A06) || this.A00 != c4846Mcd.A00 || this.A05 != c4846Mcd.A05 || !csz.areEqual(this.A0B, c4846Mcd.A0B) || !csz.areEqual(this.A02, c4846Mcd.A02) || this.A0J != c4846Mcd.A0J || !csz.areEqual(this.A04, c4846Mcd.A04) || this.A0H != c4846Mcd.A0H || !csz.areEqual(this.A07, c4846Mcd.A07) || !csz.areEqual(this.A01, c4846Mcd.A01) || this.A0D != c4846Mcd.A0D || this.A0E != c4846Mcd.A0E || this.A0G != c4846Mcd.A0G || this.A0F != c4846Mcd.A0F || this.A0L != c4846Mcd.A0L || !csz.areEqual(this.A03, c4846Mcd.A03) || !csz.areEqual(this.A0C, c4846Mcd.A0C) || !csz.areEqual(this.A08, c4846Mcd.A08) || this.A0I != c4846Mcd.A0I || this.A0K != c4846Mcd.A0K || !csz.areEqual(this.A09, c4846Mcd.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = (((18k.A0A(this.A0A) + 18o.A03(this.A06)) * 31) + this.A00) * 31;
        Integer num = this.A05;
        return 2n6.A03(this.A0K, 2n6.A03(this.A0I, ((002.A05(this.A0C, 002.A05(this.A03, 2n6.A03(this.A0L, 2n6.A03(this.A0F, 2n6.A03(this.A0G, 2n6.A03(this.A0E, 2n6.A03(this.A0D, 002.A05(this.A01, 002.A06(this.A07, 2n6.A03(this.A0H, 002.A05(this.A04, 2n6.A03(this.A0J, 002.A05(this.A02, (AbstractC1603L6w.A05(num, AbstractC4964MeY.A01(num), iA0A) + 18o.A03(this.A0B)) * 31))))))))))))) * 31) + 18o.A03(this.A08)) * 31)) + 4HW.A07(this.A09);
    }

    public String toString() {
        String str = this.A0A;
        String str2 = this.A06;
        int i = this.A00;
        Integer num = this.A05;
        String str3 = this.A0B;
        C4437MPm c4437MPm = this.A02;
        boolean z = this.A0J;
        C4788Mbf c4788Mbf = this.A04;
        boolean z2 = this.A0H;
        String str4 = this.A07;
        MetaAILoggingParams metaAILoggingParams = this.A01;
        boolean z3 = this.A0D;
        boolean z4 = this.A0E;
        boolean z5 = this.A0G;
        boolean z6 = this.A0F;
        boolean z7 = this.A0L;
        C4722Maa c4722Maa = this.A03;
        List list = this.A0C;
        String str5 = this.A08;
        boolean z8 = this.A0I;
        boolean z9 = this.A0K;
        String str6 = this.A09;
        StringBuilder sbA0w = 001.A0w("WriteWithAIParams(surfaceSessionId=", str);
        sbA0w.append(", appSessionId=");
        sbA0w.append(str2);
        sbA0w.append(", numberOfOutputs=");
        sbA0w.append(i);
        sbA0w.append(", surface=");
        sbA0w.append(num != null ? AbstractC4964MeY.A01(num) : "null");
        sbA0w.append(", surfaceStringOverride=");
        sbA0w.append(str3);
        sbA0w.append(", writeWithAIContext=");
        sbA0w.append(c4437MPm);
        sbA0w.append(", streamingEnabled=");
        sbA0w.append(z);
        sbA0w.append(", uiConfig=");
        sbA0w.append(c4788Mbf);
        sbA0w.append(", plaintextResultEnabled=");
        sbA0w.append(z2);
        sbA0w.append(", bottomSheetSessionId=");
        sbA0w.append(str4);
        sbA0w.append(", loggingParams=");
        sbA0w.append(metaAILoggingParams);
        sbA0w.append(", initialContentEditingEnabled=");
        sbA0w.append(z3);
        sbA0w.append(", isAutoFocusTextInputEnabled=");
        sbA0w.append(z4);
        sbA0w.append(", isUsingMMLLM=");
        sbA0w.append(z5);
        sbA0w.append(", isE2EENux=");
        sbA0w.append(z6);
        sbA0w.append(", useDeidentifiedStreaming=");
        sbA0w.append(z7);
        sbA0w.append(", preqParams=");
        sbA0w.append(c4722Maa);
        sbA0w.append(", prefetchedTonePills=");
        sbA0w.append(list);
        sbA0w.append(", prefetchedSuggestion=");
        sbA0w.append((Object) null);
        sbA0w.append(", entryPoint=");
        sbA0w.append(str5);
        sbA0w.append(", shouldUseOverrideRequestURL=");
        sbA0w.append(z8);
        sbA0w.append(", successfulVideoUpload=");
        sbA0w.append(z9);
        return 4HX.A0l(", mediaId=", str6, sbA0w);
    }
}
