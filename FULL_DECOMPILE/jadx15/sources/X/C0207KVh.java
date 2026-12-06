package X;

import com.facebook.graphql.calls.GraphQlCallInput;

/* JADX INFO: renamed from: X.KVh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0207KVh implements 4Gb {
    public Integer A00;
    public String A01;
    public String A02;

    public 1bk AeY() {
        1bk r6 = new 1bk(91);
        072 r3 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "conversation_depth");
        072.A00(r3, (Object) null, "customer_id");
        072.A00(r3, (Object) null, "page_id");
        072.A00(r3, this.A01, "customer_id");
        072.A00(r3, this.A02, "page_id");
        072.A00(r3, this.A00, "conversation_depth");
        r6.A06().A0H(r3, "messenger_p2b_thread_context");
        return r6;
    }

    public Long BBs() {
        return 18m.A0b();
    }

    public String DLz() {
        String str = this.A02;
        String str2 = this.A01;
        Integer num = this.A00;
        StringBuilder sbA0w = 001.A0w("type:ConversationFeedback|pageId:", str);
        sbA0w.append("|customerId:");
        sbA0w.append(str2);
        return 002.A0J(num, "|conversationDepth:", sbA0w);
    }
}
