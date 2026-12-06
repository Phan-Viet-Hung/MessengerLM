package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MAB extends MJM {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MAB) && this.A00 == ((MAB) obj).A00);
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return Dhj.A08(1 != iIntValue ? "NUX_DISCLAIMERS" : "NUX_VOICE_SELECTOR", iIntValue);
    }

    public String toString() {
        String str;
        Integer num = this.A00;
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "NUX_DISCLAIMERS" : "NUX_VOICE_SELECTOR";
        } else {
            str = "null";
        }
        return 18k.A0x("Dismissed(stage=", str);
    }
}
