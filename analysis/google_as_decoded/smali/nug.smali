.class public final Lnug;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lnun;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lnun;I)V
    .locals 0

    .line 1
    iput p2, p0, Lnug;->b:I

    iput-object p1, p0, Lnug;->a:Lnun;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lnun;I[C)V
    .locals 0

    .line 2
    iput p2, p0, Lnug;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnug;->a:Lnun;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lnug;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lnug;->a:Lnun;

    .line 10
    .line 11
    invoke-virtual {p0}, Lnii;->d()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lnug;->a:Lnun;

    .line 16
    .line 17
    iput-object v1, v0, Lnun;->q:Lpar;

    .line 18
    .line 19
    iget-object v0, v0, Lnun;->i:Lnui;

    .line 20
    .line 21
    invoke-virtual {v0}, Lnui;->c()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lnug;->a:Lnun;

    .line 25
    .line 26
    invoke-virtual {p0}, Lnii;->d()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Lnug;->a:Lnun;

    .line 31
    .line 32
    iput-object v1, v0, Lnun;->p:Lpar;

    .line 33
    .line 34
    iget-object v0, v0, Lnun;->i:Lnui;

    .line 35
    .line 36
    invoke-virtual {v0}, Lnui;->e()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object p0, p0, Lnug;->a:Lnun;

    .line 43
    .line 44
    invoke-virtual {p0}, Lnii;->d()V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
