package X;

import com.facebook.graphql.calls.GraphQlCallInput;

/* JADX INFO: renamed from: X.KVi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0208KVi implements 4Gb {
    public Integer A00;
    public String A01;
    public String A02;

    public 1bk AeY() {
        1bk r6 = new 1bk(91);
        072 r3 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "conversation_depth");
        072.A00(r3, (Object) null, "customer_id");
        072.A00(r3, (Object) null, "page_id");
        072.A00(r3, this.A00, "conversation_depth");
        072.A00(r3, this.A01, "page_id");
        072.A00(r3, this.A02, "customer_id");
        r6.A06().A0H(r3, "messenger_p2b_thread_context");
        return r6;
    }

    public Long BBs() {
        return null;
    }

    public String DLz() {
        Integer num = this.A00;
        String str = this.A02;
        String str2 = this.A01;
        StringBuilder sbA0t = 001.A0t(num, "type:MarketingMessageOptIn|conversationDepth:");
        sbA0t.append("|customerId:");
        sbA0t.append(str);
        return 18n.A0W("|pageId:", str2, sbA0t);
    }
}
