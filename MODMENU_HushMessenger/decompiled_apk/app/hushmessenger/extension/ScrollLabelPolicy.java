package app.hushmessenger.extension;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class ScrollLabelPolicy {
    float downX;
    float downY;
    float lastY;
    final float threshold;
    boolean tracking;
    float travel;
    boolean vertical;

    ScrollLabelPolicy(float f) {
        this.threshold = f;
    }

    void down(float f, float f2, boolean z) {
        this.downX = f;
        this.lastY = f2;
        this.downY = f2;
        this.travel = 0.0f;
        this.tracking = z;
        this.vertical = false;
    }

    void cancel() {
        this.tracking = false;
        this.travel = 0.0f;
    }

    int move(float f, float f2) {
        if (!this.tracking) {
            return -1;
        }
        float f3 = f - this.downX;
        float f4 = f2 - this.downY;
        float f5 = f2 - this.lastY;
        this.lastY = f2;
        if (!this.vertical && Math.abs(f3) > this.threshold && Math.abs(f3) > Math.abs(f4) * 1.25f) {
            cancel();
            return -1;
        }
        if (!this.vertical) {
            if (Math.abs(f4) < this.threshold || Math.abs(f4) < Math.abs(f3) * 1.2f) {
                return -1;
            }
            this.vertical = true;
        }
        if (Math.signum(f5) != Math.signum(this.travel)) {
            this.travel = f5;
        } else {
            this.travel += f5;
        }
        if (Math.abs(this.travel) < this.threshold) {
            return -1;
        }
        int i = this.travel <= 0.0f ? 0 : 1;
        this.travel = 0.0f;
        return i;
    }
}
