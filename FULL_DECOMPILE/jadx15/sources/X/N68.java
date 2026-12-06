package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N68 implements InterfaceC7007Nbc {
    public Double A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;

    public static N68 A00(L76 l76) {
        String strA0E = l76.A0E("story_id");
        String strA0E2 = l76.A0E("actor_name");
        String strA0E3 = l76.A0E("actor_image_url");
        String strA0E4 = l76.A0E("image_url");
        String strA0E5 = l76.A0E("message");
        Double dValueOf = Double.valueOf(l76.A03("media_aspect_ratio"));
        N68 n68 = new N68();
        n68.A05 = strA0E;
        n68.A02 = strA0E2;
        n68.A01 = strA0E3;
        n68.A03 = strA0E4;
        n68.A04 = strA0E5;
        n68.A00 = dValueOf;
        n68.A06 = QJa.A00;
        return n68;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "search_ad";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N68) {
                N68 n68 = (N68) obj;
                if (!csz.areEqual(this.A05, n68.A05) || !csz.areEqual(this.A02, n68.A02) || !csz.areEqual(this.A01, n68.A01) || !csz.areEqual(this.A03, n68.A03) || !csz.areEqual(this.A04, n68.A04) || !csz.areEqual(this.A00, n68.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((18o.A03(this.A05) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A02;
        String str3 = this.A01;
        String str4 = this.A03;
        String str5 = this.A04;
        Double d = this.A00;
        StringBuilder sbA0w = 001.A0w("SearchAdSectionContent(storyId=", str);
        sbA0w.append(", actorName=");
        sbA0w.append(str2);
        sbA0w.append(", actorImageUri=");
        sbA0w.append(str3);
        sbA0w.append(", imageUri=");
        sbA0w.append(str4);
        sbA0w.append(", postText=");
        sbA0w.append(str5);
        return 18n.A0U(d, ", mediaAspectRatio=", sbA0w);
    }
}
