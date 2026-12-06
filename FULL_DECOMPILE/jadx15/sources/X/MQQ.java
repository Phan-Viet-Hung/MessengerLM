package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQQ {
    public int A00;
    public int A01;
    public int A02;

    public final int A00(int i) {
        double dLog;
        double dLog2;
        int i2 = this.A00;
        int i3 = this.A01;
        if (i2 > i3) {
            double dA01 = A01(i);
            double d = i3;
            if (i3 > 0) {
                dLog = Math.log(dA01 / d);
                dLog2 = Math.log(((double) i2) / d);
            } else {
                dLog = dA01 - d;
                dLog2 = ((double) i2) - d;
            }
            int iA00 = 20T.A00((dLog / dLog2) * 1000000.0d);
            if (iA00 >= 0) {
                if (iA00 > 1000000) {
                    return 1000000;
                }
                return iA00;
            }
        }
        return 0;
    }

    public final int A01(long j) {
        int i = this.A01;
        return (int) 1Zw.A0A(j, i, Math.max(i, this.A00));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQQ) {
                MQQ mqq = (MQQ) obj;
                if (this.A01 != mqq.A01 || this.A00 != mqq.A00 || this.A02 != mqq.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A01 * 31) + this.A00) * 31) + this.A02;
    }

    public String toString() {
        return 0SF.A12("ArenaPickSliderRange(minimum=", ", maximum=", ", step=", ")", this.A01, this.A00, this.A02);
    }
}
