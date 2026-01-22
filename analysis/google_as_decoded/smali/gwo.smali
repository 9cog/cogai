.class public final synthetic Lgwo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhel;


# instance fields
.field public final synthetic a:Lecy;


# direct methods
.method public synthetic constructor <init>(Lecy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgwo;->a:Lecy;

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
.method public final m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lgvy;

    .line 2
    .line 3
    iget v0, p1, Lgvy;->b:I

    .line 4
    .line 5
    check-cast p2, Lgvy;

    .line 6
    .line 7
    iget p2, p2, Lgvy;->b:I

    .line 8
    .line 9
    sget-object v1, Lgwp;->a:Llph;

    .line 10
    .line 11
    if-eq v0, p2, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lgwo;->a:Lecy;

    .line 14
    .line 15
    sget-object p2, Lgwp;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v0, "provideModelSynchronizer"

    .line 22
    .line 23
    const/16 v1, 0x39

    .line 24
    .line 25
    const-string v2, "com/google/android/apps/miphone/aiai/viewsemantics/config/impl/ViewSemanticsModelSynchronizerModule"

    .line 26
    .line 27
    const-string v3, "ViewSemanticsModelSynchronizerModule.java"

    .line 28
    .line 29
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Llpe;

    .line 34
    .line 35
    iget v0, p1, Lgvy;->b:I

    .line 36
    .line 37
    const-string v1, "VS modelVersion: %s"

    .line 38
    .line 39
    invoke-interface {p2, v1, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    iget p1, p1, Lgvy;->b:I

    .line 43
    .line 44
    invoke-interface {p0, p1}, Lecy;->c(I)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
    .line 48
    .line 49
    .line 50
.end method
