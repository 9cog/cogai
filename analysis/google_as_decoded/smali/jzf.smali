.class public final synthetic Ljzf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lkac;


# direct methods
.method public synthetic constructor <init>(Lkac;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljzf;->a:Lkac;

    .line 5
    .line 6
    return-void
    .line 7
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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 3

    .line 1
    iget-object p0, p0, Ljzf;->a:Lkac;

    .line 2
    .line 3
    check-cast p1, Lmpk;

    .line 4
    .line 5
    new-instance v0, Lbdy;

    .line 6
    .line 7
    iget-object v1, p0, Lkac;->e:Landroid/content/SharedPreferences;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, v2}, Lbdy;-><init>(Ljava/lang/Object;[B)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lkac;->f:Lpac;

    .line 14
    .line 15
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-interface {p0, v0, p1}, Lkab;->a(Lbdy;Lmpk;)Lmpk;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
