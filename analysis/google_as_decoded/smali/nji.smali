.class public final Lnji;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Z

.field public final b:I

.field public final c:I

.field public final d:Lpar;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ZLpar;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lnji;->a:Z

    const/4 p1, 0x5

    iput p1, p0, Lnji;->b:I

    iput p1, p0, Lnji;->c:I

    const-string p1, "autoLoadBalancerFactory"

    invoke-static {p2, p1}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object p2, p0, Lnji;->d:Lpar;

    return-void
.end method
