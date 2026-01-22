.class public final synthetic Laxt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lbdx;


# direct methods
.method public synthetic constructor <init>(Lbdx;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Laxt;->a:Lbdx;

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
.method public final call()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Laxt;->a:Lbdx;

    .line 2
    .line 3
    iget-object p0, p0, Lbdx;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Landroidx/work/impl/WorkDatabase;

    .line 6
    .line 7
    const-string v0, "next_alarm_manager_id"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lwo;->s(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
    .line 18
.end method
