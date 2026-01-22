.class Lk5/e$b;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk5/e;->f(Z)Lk5/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk5/w<",
        "Ljava/lang/Number;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lk5/e;


# direct methods
.method constructor <init>(Lk5/e;)V
    .locals 0

    iput-object p1, p0, Lk5/e$b;->a:Lk5/e;

    invoke-direct {p0}, Lk5/w;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls5/a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lk5/e$b;->e(Ls5/a;)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ls5/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p0, p1, p2}, Lk5/e$b;->f(Ls5/c;Ljava/lang/Number;)V

    return-void
.end method

.method public e(Ls5/a;)Ljava/lang/Float;
    .locals 2

    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v0

    sget-object v1, Ls5/b;->NULL:Ls5/b;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Ls5/a;->K()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p1}, Ls5/a;->D()D

    move-result-wide v0

    double-to-float p1, v0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

.method public f(Ls5/c;Ljava/lang/Number;)V
    .locals 3

    if-nez p2, :cond_0

    invoke-virtual {p1}, Ls5/c;->y()Ls5/c;

    return-void

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result v0

    float-to-double v1, v0

    invoke-static {v1, v2}, Lk5/e;->d(D)V

    instance-of v1, p2, Ljava/lang/Float;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    :goto_0
    invoke-virtual {p1, p2}, Ls5/c;->R(Ljava/lang/Number;)Ls5/c;

    return-void
.end method
