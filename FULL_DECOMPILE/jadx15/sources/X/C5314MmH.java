package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MmH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5314MmH {
    public EnumC4097MBr A00;
    public NR5 A01;
    public CharSequence A02;
    public CharSequence A03;
    public CharSequence A04;
    public Integer A05;
    public Function0 A06;

    public C5314MmH() {
        Integer num = 0Rv.A00;
        N0A n0a = N0A.A00;
        this.A03 = null;
        this.A04 = null;
        this.A00 = null;
        this.A02 = null;
        this.A06 = null;
        this.A05 = num;
        this.A01 = n0a;
    }

    public static void A00(C5314MmH c5314MmH, CharSequence charSequence) {
        c5314MmH.A03 = charSequence;
        c5314MmH.A00 = EnumC4097MBr.Error;
    }

    public static void A01(C5314MmH c5314MmH, Object obj) {
        c5314MmH.A03 = ((Fragment) obj).requireContext().getString(2132029620);
        c5314MmH.A00 = EnumC4097MBr.NegativeFeedback;
    }

    public static void A02(C5314MmH c5314MmH, Object obj) {
        c5314MmH.A03 = ((Fragment) obj).requireContext().getString(2132029705);
        c5314MmH.A00 = EnumC4097MBr.PositiveFeedback;
    }

    public static void A03(C5314MmH c5314MmH, Object obj) {
        c5314MmH.A03 = ((Context) obj).getString(2132029408);
        c5314MmH.A00 = EnumC4097MBr.Success;
    }

    public static void A04(C5314MmH c5314MmH, Object obj) {
        c5314MmH.A03 = ((Context) obj).getString(2132029406);
        c5314MmH.A00 = EnumC4097MBr.Error;
    }
}
