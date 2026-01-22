.class final Ldpj;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ldpj;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldpj;

    .line 2
    .line 3
    invoke-direct {v0}, Ldpj;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldpj;->a:Ldpj;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lizc;

    .line 2
    .line 3
    const-string p0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "eventId"

    .line 9
    .line 10
    sget-object v0, Lizx;->c:Lizx;

    .line 11
    .line 12
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 13
    .line 14
    .line 15
    const-string p0, "packageName"

    .line 16
    .line 17
    sget-object v0, Lizx;->c:Lizx;

    .line 18
    .line 19
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 20
    .line 21
    .line 22
    const-string p0, "dataSource"

    .line 23
    .line 24
    sget-object v0, Lizx;->c:Lizx;

    .line 25
    .line 26
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 27
    .line 28
    .line 29
    const-string p0, "userActivity"

    .line 30
    .line 31
    sget-object v0, Lizx;->c:Lizx;

    .line 32
    .line 33
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "conversationThread"

    .line 37
    .line 38
    sget-object v0, Lizx;->c:Lizx;

    .line 39
    .line 40
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 41
    .line 42
    .line 43
    const-string p0, "messageType"

    .line 44
    .line 45
    sget-object v0, Lizx;->c:Lizx;

    .line 46
    .line 47
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 48
    .line 49
    .line 50
    const-string p0, "isNew"

    .line 51
    .line 52
    sget-object v0, Lizx;->c:Lizx;

    .line 53
    .line 54
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 55
    .line 56
    .line 57
    const-string p0, "timestamp"

    .line 58
    .line 59
    sget-object v0, Lizo;->c:Lizo;

    .line 60
    .line 61
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Locn;->a:Locn;

    .line 65
    .line 66
    return-object p0
    .line 67
    .line 68
    .line 69
.end method
