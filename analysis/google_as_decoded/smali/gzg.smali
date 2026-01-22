.class public final Lgzg;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ldyt;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ldyu;

    .line 2
    .line 3
    const-class v1, Ldyx;

    .line 4
    .line 5
    const-string v2, "task_locus_id"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ldyu;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lgzg;->a:Ldyt;

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public static a(Lbqq;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p0}, Lbqq;->a()Lbrc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lgzg;->a:Ldyt;

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Lbqq;->c(Lbrc;Ldyt;)Ldyw;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ldyx;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Ldyx;->a:Ljava/lang/String;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string p0, ""

    .line 19
    .line 20
    :goto_0
    return-object p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
