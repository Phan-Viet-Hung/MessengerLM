package X;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.MuE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5706MuE implements YjC {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFreemiumController$1";
    public final /* synthetic */ 7PP A00;
    public final /* synthetic */ boolean A01;

    public C5706MuE(7PP r1, boolean z) {
        this.A01 = z;
        this.A00 = r1;
    }

    public /* synthetic */ String AzN() {
        return null;
    }

    public void ERc(Object obj) {
        7PP r1 = this.A00;
        7PP.A02(r1);
        if (obj instanceof AtomicBoolean) {
            AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
            if (atomicBoolean.get()) {
                return;
            }
            7PP.A01(r1);
            atomicBoolean.set(true);
        }
    }

    public void EVX(Object obj) {
        if (this.A01) {
            7Br.A0L(this.A00.A01).A0Z((4Gd) null, "switch_to_paid_mode_zero_balance_freemium_result", (String) null);
        }
        7PP.A02(this.A00);
    }

    public /* synthetic */ boolean EZB(Wpo wpo, Object obj) {
        return false;
    }

    public /* synthetic */ boolean FYO() {
        return false;
    }
}
