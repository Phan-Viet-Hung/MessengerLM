package X;

import com.google.common.base.Function;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXW implements Function {
    public static final KXW A00 = new KXW();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        csz.A0n(th);
        0sS.A0N("EmojiSearchTokenCache", th, "Emoji keyword fetch failed; searches answer from an empty cache for this process");
        return Unit.INSTANCE;
    }
}
