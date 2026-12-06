package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.composer.quickreply.p2bpersistentmenu.P2BPersistentMenuItemRepositoryImpl;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI2 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public int A01;
    public long A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI2(Gwx gwx, P2BPersistentMenuItemRepositoryImpl p2BPersistentMenuItemRepositoryImpl, 5Bx r4, long j) {
        super(2, r4);
        this.$t = 0;
        this.A08 = p2BPersistentMenuItemRepositoryImpl;
        this.A07 = gwx;
        this.A02 = j;
    }

    public static StatusElementModel.StatusMusicElementModel A00(StatusElementModel.StatusMusicElementModel statusMusicElementModel, Object obj) {
        0V3[] r0 = StatusElementModel.StatusMusicElementModel.A0L;
        Long l = statusMusicElementModel.A04;
        String str = statusMusicElementModel.A07;
        String str2 = statusMusicElementModel.A06;
        Boolean bool = statusMusicElementModel.A01;
        String str3 = statusMusicElementModel.A0C;
        String str4 = statusMusicElementModel.A0G;
        String str5 = statusMusicElementModel.A0D;
        String str6 = statusMusicElementModel.A0F;
        String str7 = statusMusicElementModel.A0E;
        long j = statusMusicElementModel.A00;
        Long l2 = statusMusicElementModel.A05;
        String str8 = statusMusicElementModel.A08;
        Boolean bool2 = statusMusicElementModel.A02;
        boolean z = statusMusicElementModel.A0K;
        String str9 = statusMusicElementModel.A0I;
        String str10 = statusMusicElementModel.A0H;
        List list = statusMusicElementModel.A0J;
        String str11 = statusMusicElementModel.A0B;
        String str12 = statusMusicElementModel.A09;
        String str13 = statusMusicElementModel.A0A;
        csz.A0q(str13, 20);
        return new StatusElementModel.StatusMusicElementModel(bool, bool2, (Integer) obj, l, l2, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, list, j, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final 5Bx create(Object obj, 5Bx r11) throws 0S4 {
        switch (this.$t) {
            case 0:
                return new NI2((Gwx) this.A07, (P2BPersistentMenuItemRepositoryImpl) this.A08, r11, this.A02);
            case TonePalette.NEUTRAL /* 1 */:
                return new NI2((StatusComposerViewModel) this.A08, (StatusElementModel.StatusMusicElementModel) this.A07, r11, 1);
            default:
                super/*X.5oG*/.create(obj, r11);
                throw 0S4.createAndThrow();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
            default:
                return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:33:0x00de  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010c, code lost:
    
        if (r2.collect(r1, r14) == r5) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NI2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI2(StatusComposerViewModel statusComposerViewModel, StatusElementModel.StatusMusicElementModel statusMusicElementModel, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A08 = statusComposerViewModel;
        this.A07 = statusMusicElementModel;
    }
}
