package X;

import com.facebook.graphql.calls.GraphQlCallInput;

/* JADX INFO: renamed from: X.KVj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0209KVj implements 4Gb {
    public final String A00;
    public final String A01;
    public final String A02;

    public C0209KVj(String str, String str2, String str3) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str3;
    }

    public 1bk AeY() {
        1bk r5 = new 1bk(91);
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A00;
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, str, "community_id");
        072.A00(r2, str2, "fb_group_id");
        072.A00(r2, str3, "thread_id");
        r5.A06().A0H(r2, "community_messaging_context");
        return r5;
    }

    public Long BBs() {
        return 18m.A0b();
    }

    public String DLz() {
        return 0SF.A1B("type:CommunityMessaging|communityId:", this.A01, "|fbGroupId:", this.A02, "|threadId:", this.A00);
    }
}
