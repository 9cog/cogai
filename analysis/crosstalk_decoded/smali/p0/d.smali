.class public Lp0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp0/d$b;
    }
.end annotation


# instance fields
.field private a:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lp0/d;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lp0/e;

.field public final c:Lp0/d$b;

.field public d:Lp0/d;

.field public e:I

.field f:I

.field g:Lo0/i;


# direct methods
.method public constructor <init>(Lp0/e;Lp0/d$b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lp0/d;->a:Ljava/util/HashSet;

    const/4 v0, 0x0

    iput v0, p0, Lp0/d;->e:I

    const/4 v0, -0x1

    iput v0, p0, Lp0/d;->f:I

    iput-object p1, p0, Lp0/d;->b:Lp0/e;

    iput-object p2, p0, Lp0/d;->c:Lp0/d$b;

    return-void
.end method


# virtual methods
.method public a(Lp0/d;I)Z
    .locals 2

    const/4 v0, -0x1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v0, v1}, Lp0/d;->b(Lp0/d;IIZ)Z

    move-result p1

    return p1
.end method

.method public b(Lp0/d;IIZ)Z
    .locals 2

    const/4 v0, 0x1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lp0/d;->l()V

    return v0

    :cond_0
    const/4 v1, 0x0

    if-nez p4, :cond_1

    invoke-virtual {p0, p1}, Lp0/d;->k(Lp0/d;)Z

    move-result p4

    if-nez p4, :cond_1

    return v1

    :cond_1
    iput-object p1, p0, Lp0/d;->d:Lp0/d;

    iget-object p4, p1, Lp0/d;->a:Ljava/util/HashSet;

    if-nez p4, :cond_2

    new-instance p4, Ljava/util/HashSet;

    invoke-direct {p4}, Ljava/util/HashSet;-><init>()V

    iput-object p4, p1, Lp0/d;->a:Ljava/util/HashSet;

    :cond_2
    iget-object p1, p0, Lp0/d;->d:Lp0/d;

    iget-object p1, p1, Lp0/d;->a:Ljava/util/HashSet;

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    if-lez p2, :cond_3

    iput p2, p0, Lp0/d;->e:I

    goto :goto_0

    :cond_3
    iput v1, p0, Lp0/d;->e:I

    :goto_0
    iput p3, p0, Lp0/d;->f:I

    return v0
.end method

.method public c()I
    .locals 3

    iget-object v0, p0, Lp0/d;->b:Lp0/e;

    invoke-virtual {v0}, Lp0/e;->O()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v0, p0, Lp0/d;->f:I

    const/4 v2, -0x1

    if-le v0, v2, :cond_1

    iget-object v0, p0, Lp0/d;->d:Lp0/d;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lp0/d;->b:Lp0/e;

    invoke-virtual {v0}, Lp0/e;->O()I

    move-result v0

    if-ne v0, v1, :cond_1

    iget v0, p0, Lp0/d;->f:I

    return v0

    :cond_1
    iget v0, p0, Lp0/d;->e:I

    return v0
.end method

.method public final d()Lp0/d;
    .locals 2

    sget-object v0, Lp0/d$a;->a:[I

    iget-object v1, p0, Lp0/d;->c:Lp0/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/AssertionError;

    iget-object v1, p0, Lp0/d;->c:Lp0/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :pswitch_0
    iget-object v0, p0, Lp0/d;->b:Lp0/e;

    iget-object v0, v0, Lp0/e;->C:Lp0/d;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lp0/d;->b:Lp0/e;

    iget-object v0, v0, Lp0/e;->E:Lp0/d;

    return-object v0

    :pswitch_2
    iget-object v0, p0, Lp0/d;->b:Lp0/e;

    iget-object v0, v0, Lp0/e;->B:Lp0/d;

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lp0/d;->b:Lp0/e;

    iget-object v0, v0, Lp0/e;->D:Lp0/d;

    return-object v0

    :pswitch_4
    const/4 v0, 0x0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public e()Lp0/e;
    .locals 1

    iget-object v0, p0, Lp0/d;->b:Lp0/e;

    return-object v0
.end method

.method public f()Lo0/i;
    .locals 1

    iget-object v0, p0, Lp0/d;->g:Lo0/i;

    return-object v0
.end method

.method public g()Lp0/d;
    .locals 1

    iget-object v0, p0, Lp0/d;->d:Lp0/d;

    return-object v0
.end method

.method public h()Lp0/d$b;
    .locals 1

    iget-object v0, p0, Lp0/d;->c:Lp0/d$b;

    return-object v0
.end method

.method public i()Z
    .locals 3

    iget-object v0, p0, Lp0/d;->a:Ljava/util/HashSet;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp0/d;

    invoke-virtual {v2}, Lp0/d;->d()Lp0/d;

    move-result-object v2

    invoke-virtual {v2}, Lp0/d;->j()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_2
    return v1
.end method

.method public j()Z
    .locals 1

    iget-object v0, p0, Lp0/d;->d:Lp0/d;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public k(Lp0/d;)Z
    .locals 5

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    invoke-virtual {p1}, Lp0/d;->h()Lp0/d$b;

    move-result-object v1

    iget-object v2, p0, Lp0/d;->c:Lp0/d$b;

    const/4 v3, 0x1

    if-ne v1, v2, :cond_3

    sget-object v1, Lp0/d$b;->BASELINE:Lp0/d$b;

    if-ne v2, v1, :cond_2

    invoke-virtual {p1}, Lp0/d;->e()Lp0/e;

    move-result-object p1

    invoke-virtual {p1}, Lp0/e;->S()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lp0/d;->e()Lp0/e;

    move-result-object p1

    invoke-virtual {p1}, Lp0/e;->S()Z

    move-result p1

    if-nez p1, :cond_2

    :cond_1
    return v0

    :cond_2
    return v3

    :cond_3
    sget-object v4, Lp0/d$a;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v4, v2

    packed-switch v2, :pswitch_data_0

    new-instance p1, Ljava/lang/AssertionError;

    iget-object v0, p0, Lp0/d;->c:Lp0/d$b;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1

    :pswitch_0
    return v0

    :pswitch_1
    sget-object v2, Lp0/d$b;->TOP:Lp0/d$b;

    if-eq v1, v2, :cond_5

    sget-object v2, Lp0/d$b;->BOTTOM:Lp0/d$b;

    if-ne v1, v2, :cond_4

    goto :goto_0

    :cond_4
    const/4 v2, 0x0

    goto :goto_1

    :cond_5
    :goto_0
    const/4 v2, 0x1

    :goto_1
    invoke-virtual {p1}, Lp0/d;->e()Lp0/e;

    move-result-object p1

    instance-of p1, p1, Lp0/h;

    if-eqz p1, :cond_8

    if-nez v2, :cond_6

    sget-object p1, Lp0/d$b;->CENTER_Y:Lp0/d$b;

    if-ne v1, p1, :cond_7

    :cond_6
    const/4 v0, 0x1

    :cond_7
    move v2, v0

    :cond_8
    return v2

    :pswitch_2
    sget-object v2, Lp0/d$b;->LEFT:Lp0/d$b;

    if-eq v1, v2, :cond_a

    sget-object v2, Lp0/d$b;->RIGHT:Lp0/d$b;

    if-ne v1, v2, :cond_9

    goto :goto_2

    :cond_9
    const/4 v2, 0x0

    goto :goto_3

    :cond_a
    :goto_2
    const/4 v2, 0x1

    :goto_3
    invoke-virtual {p1}, Lp0/d;->e()Lp0/e;

    move-result-object p1

    instance-of p1, p1, Lp0/h;

    if-eqz p1, :cond_d

    if-nez v2, :cond_b

    sget-object p1, Lp0/d$b;->CENTER_X:Lp0/d$b;

    if-ne v1, p1, :cond_c

    :cond_b
    const/4 v0, 0x1

    :cond_c
    move v2, v0

    :cond_d
    return v2

    :pswitch_3
    sget-object p1, Lp0/d$b;->BASELINE:Lp0/d$b;

    if-eq v1, p1, :cond_e

    sget-object p1, Lp0/d$b;->CENTER_X:Lp0/d$b;

    if-eq v1, p1, :cond_e

    sget-object p1, Lp0/d$b;->CENTER_Y:Lp0/d$b;

    if-eq v1, p1, :cond_e

    const/4 v0, 0x1

    :cond_e
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public l()V
    .locals 1

    iget-object v0, p0, Lp0/d;->d:Lp0/d;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lp0/d;->a:Ljava/util/HashSet;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lp0/d;->d:Lp0/d;

    const/4 v0, 0x0

    iput v0, p0, Lp0/d;->e:I

    const/4 v0, -0x1

    iput v0, p0, Lp0/d;->f:I

    return-void
.end method

.method public m(Lo0/c;)V
    .locals 2

    iget-object p1, p0, Lp0/d;->g:Lo0/i;

    if-nez p1, :cond_0

    new-instance p1, Lo0/i;

    sget-object v0, Lo0/i$a;->UNRESTRICTED:Lo0/i$a;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lo0/i;-><init>(Lo0/i$a;Ljava/lang/String;)V

    iput-object p1, p0, Lp0/d;->g:Lo0/i;

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lo0/i;->d()V

    :goto_0
    return-void
.end method

.method public n(I)V
    .locals 1

    invoke-virtual {p0}, Lp0/d;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    iput p1, p0, Lp0/d;->f:I

    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lp0/d;->b:Lp0/e;

    invoke-virtual {v1}, Lp0/e;->r()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lp0/d;->c:Lp0/d$b;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
