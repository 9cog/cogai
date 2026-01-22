.class final Lfwt;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfwt;

.field public static final b:Lfwt;


# instance fields
.field private final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfwt;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lfwt;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfwt;->b:Lfwt;

    .line 8
    .line 9
    new-instance v0, Lfwt;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Lfwt;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfwt;->a:Lfwt;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfwt;->c:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget p0, p0, Lfwt;->c:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    check-cast p1, Lizc;

    .line 11
    .line 12
    const-string p0, "$this$dataTypeDescriptor"

    .line 13
    .line 14
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p0, "contactName"

    .line 18
    .line 19
    sget-object v0, Lizx;->c:Lizx;

    .line 20
    .line 21
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 22
    .line 23
    .line 24
    const-string p0, "packageName"

    .line 25
    .line 26
    sget-object v0, Lizx;->c:Lizx;

    .line 27
    .line 28
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "isSender"

    .line 32
    .line 33
    sget-object v0, Lizg;->c:Lizg;

    .line 34
    .line 35
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, Lizq;

    .line 39
    .line 40
    sget v0, Logx;->a:I

    .line 41
    .line 42
    new-instance v0, Logj;

    .line 43
    .line 44
    const-class v1, Lfvl;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    sget-object v1, Lfwt;->b:Lfwt;

    .line 50
    .line 51
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId"

    .line 52
    .line 53
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 58
    .line 59
    .line 60
    const-string v0, "conversationThreadIds"

    .line 61
    .line 62
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Locn;->a:Locn;

    .line 66
    .line 67
    return-object p0
    .line 68
    .line 69
.end method
