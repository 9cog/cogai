.class public final Li8/x1$d;
.super Ln8/s$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li8/x1;->o(Ljava/lang/Object;Li8/b2;Li8/w1;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:Li8/x1;

.field final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ln8/s;Li8/x1;Ljava/lang/Object;)V
    .locals 0

    iput-object p2, p0, Li8/x1$d;->d:Li8/x1;

    iput-object p3, p0, Li8/x1$d;->e:Ljava/lang/Object;

    invoke-direct {p0, p1}, Ln8/s$a;-><init>(Ln8/s;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ln8/s;

    invoke-virtual {p0, p1}, Li8/x1$d;->f(Ln8/s;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public f(Ln8/s;)Ljava/lang/Object;
    .locals 1

    iget-object p1, p0, Li8/x1$d;->d:Li8/x1;

    invoke-virtual {p1}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Li8/x1$d;->e:Ljava/lang/Object;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    invoke-static {}, Ln8/r;->a()Ljava/lang/Object;

    move-result-object p1

    :goto_1
    return-object p1
.end method
