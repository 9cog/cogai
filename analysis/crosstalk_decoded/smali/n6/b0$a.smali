.class final synthetic Ln6/b0$a;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/b0;->onAttachedToActivity(Ly6/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1000
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/j;",
        "Ly7/l<",
        "Lf7/p;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-class v3, Ly6/c;

    const/4 v1, 0x1

    const-string v4, "addRequestPermissionsResultListener"

    const-string v5, "addRequestPermissionsResultListener(Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;)V"

    const/4 v6, 0x0

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/j;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final d(Lf7/p;)V
    .locals 1

    const-string v0, "p0"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    check-cast v0, Ly6/c;

    invoke-interface {v0, p1}, Ly6/c;->e(Lf7/p;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lf7/p;

    invoke-virtual {p0, p1}, Ln6/b0$a;->d(Lf7/p;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
