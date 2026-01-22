.class public final Lq3/e3;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lq3/dd;

.field private b:Ljava/lang/Boolean;

.field private c:Lq3/bh;

.field private d:Lq3/k1;

.field private e:Lq3/k1;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lq3/e3;)Lq3/k1;
    .locals 0

    iget-object p0, p0, Lq3/e3;->d:Lq3/k1;

    return-object p0
.end method

.method static bridge synthetic b(Lq3/e3;)Lq3/k1;
    .locals 0

    iget-object p0, p0, Lq3/e3;->e:Lq3/k1;

    return-object p0
.end method

.method static bridge synthetic i(Lq3/e3;)Lq3/dd;
    .locals 0

    iget-object p0, p0, Lq3/e3;->a:Lq3/dd;

    return-object p0
.end method

.method static bridge synthetic j(Lq3/e3;)Lq3/bh;
    .locals 0

    iget-object p0, p0, Lq3/e3;->c:Lq3/bh;

    return-object p0
.end method

.method static bridge synthetic k(Lq3/e3;)Ljava/lang/Boolean;
    .locals 0

    iget-object p0, p0, Lq3/e3;->b:Ljava/lang/Boolean;

    return-object p0
.end method


# virtual methods
.method public final c(Lq3/k1;)Lq3/e3;
    .locals 0

    iput-object p1, p0, Lq3/e3;->d:Lq3/k1;

    return-object p0
.end method

.method public final d(Lq3/k1;)Lq3/e3;
    .locals 0

    iput-object p1, p0, Lq3/e3;->e:Lq3/k1;

    return-object p0
.end method

.method public final e(Lq3/dd;)Lq3/e3;
    .locals 0

    iput-object p1, p0, Lq3/e3;->a:Lq3/dd;

    return-object p0
.end method

.method public final f(Ljava/lang/Boolean;)Lq3/e3;
    .locals 0

    iput-object p1, p0, Lq3/e3;->b:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final g(Lq3/bh;)Lq3/e3;
    .locals 0

    iput-object p1, p0, Lq3/e3;->c:Lq3/bh;

    return-object p0
.end method

.method public final h()Lq3/g3;
    .locals 2

    new-instance v0, Lq3/g3;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/g3;-><init>(Lq3/e3;Lq3/f3;)V

    return-object v0
.end method
