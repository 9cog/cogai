.class public final synthetic Lkec;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkdk;


# instance fields
.field public final synthetic a:Lkeh;


# direct methods
.method public synthetic constructor <init>(Lkeh;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkec;->a:Lkeh;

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
.method public final a(Licq;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lkec;->a:Lkeh;

    .line 2
    .line 3
    invoke-virtual {p1}, Licq;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lkeh;->f(Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iput-object p1, p0, Lkeh;->o:Licq;

    .line 15
    .line 16
    iget-object p1, p0, Lkeh;->g:Lkbq;

    .line 17
    .line 18
    invoke-virtual {p1}, Lkbq;->a()V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-virtual {p0, p1}, Lkeh;->f(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
