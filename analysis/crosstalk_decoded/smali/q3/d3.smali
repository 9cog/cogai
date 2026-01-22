.class public final Lq3/d3;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lq3/g3;

.field private b:Ljava/lang/Integer;

.field private c:Lq3/ec;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic d(Lq3/d3;)Lq3/g3;
    .locals 0

    iget-object p0, p0, Lq3/d3;->a:Lq3/g3;

    return-object p0
.end method

.method static bridge synthetic f(Lq3/d3;)Lq3/ec;
    .locals 0

    iget-object p0, p0, Lq3/d3;->c:Lq3/ec;

    return-object p0
.end method

.method static bridge synthetic g(Lq3/d3;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lq3/d3;->b:Ljava/lang/Integer;

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Integer;)Lq3/d3;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const v0, 0x7fffffff

    and-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lq3/d3;->b:Ljava/lang/Integer;

    return-object p0
.end method

.method public final b(Lq3/ec;)Lq3/d3;
    .locals 0

    iput-object p1, p0, Lq3/d3;->c:Lq3/ec;

    return-object p0
.end method

.method public final c(Lq3/g3;)Lq3/d3;
    .locals 0

    iput-object p1, p0, Lq3/d3;->a:Lq3/g3;

    return-object p0
.end method

.method public final e()Lq3/i3;
    .locals 2

    new-instance v0, Lq3/i3;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/i3;-><init>(Lq3/d3;Lq3/h3;)V

    return-object v0
.end method
