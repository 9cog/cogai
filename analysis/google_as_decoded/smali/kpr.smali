.class public final Lkpr;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lkpr;-><init>(ILkpd;)V

    return-void
.end method

.method public constructor <init>(ILjava/util/Map;[B)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lkpr;->a:I

    if-eqz p2, :cond_0

    invoke-static {p2}, Llgy;->h(Ljava/util/Map;)Llgy;

    :cond_0
    iput-object p3, p0, Lkpr;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(ILkpd;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lkpr;->a:I

    iput-object p2, p0, Lkpr;->b:Ljava/lang/Object;

    const/4 p0, 0x4

    if-ne p1, p0, :cond_0

    const-string p0, "CompatService cannot be null when state is connected"

    invoke-static {p2, p0}, Lknj;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(I[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    iput-object p2, p0, Lkpr;->b:Ljava/lang/Object;

    iput p1, p0, Lkpr;->a:I

    return-void
.end method

.method public constructor <init>(Landroid/graphics/Typeface;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkpr;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    iput p1, p0, Lkpr;->a:I

    return-void
.end method
