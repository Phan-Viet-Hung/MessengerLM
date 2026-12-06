package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.meta.wearable.acdc.sdk.store.AppRecordStore;
import com.meta.wearable.acdc.sdk.store.DeviceRecordStore;
import com.meta.wearable.acdc.sdk.store.ManifestRecordStore;

/* JADX INFO: renamed from: X.Kdt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0415Kdt extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0415Kdt(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A02 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A01 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((BackgroundAccountNotificationManager) this.A02).A01(this);
            case TonePalette.NEUTRAL /* 1 */:
                return AppRecordStore.Companion.A00((Context) null, (AppRecordStore.Companion) this.A02, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return DeviceRecordStore.Companion.A00((Context) null, (DeviceRecordStore.Companion) this.A02, this);
            default:
                return ManifestRecordStore.Companion.A00((Context) null, (ManifestRecordStore.Companion) this.A02, this);
        }
    }
}
