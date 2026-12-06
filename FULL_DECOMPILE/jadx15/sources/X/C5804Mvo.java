package X;

import com.facebook.odin.model.FeatureData;
import com.facebook.odin.model.OdinContext;
import com.facebook.odin.model.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: renamed from: X.Mvo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5804Mvo implements Sc2 {
    public long A00;

    public AUr AoG(OdinContext odinContext) {
        ArrayList arrayListA0z = 001.A0z();
        TimeZone timeZone = TimeZone.getDefault();
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date(this.A00));
        double d = calendar.get(7);
        double d2 = calendar.get(11);
        double d3 = ((double) calendar.get(12)) + (24.0d * d * 60.0d) + (60.0d * d2);
        long offset = timeZone.getOffset(calendar.getTimeInMillis()) / 1000;
        Type type = Type.A03;
        arrayListA0z.add(new FeatureData(type, "7020005", (String) null, d, 0.0f, 32756, 0L));
        arrayListA0z.add(new FeatureData(type, "7020006", (String) null, d2, 0.0f, 32756, 0L));
        arrayListA0z.add(new FeatureData(type, "7020007", (String) null, d3, 0.0f, 32756, 0L));
        arrayListA0z.add(new FeatureData(Type.A05, "7020008", (String) null, 0.0d, 0.0f, 32760, offset));
        return new AUr(true, (String) null, arrayListA0z);
    }
}
