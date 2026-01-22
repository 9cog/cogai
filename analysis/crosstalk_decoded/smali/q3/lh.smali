.class public final synthetic Lq3/lh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lq3/rh;


# direct methods
.method public synthetic constructor <init>(Lq3/rh;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq3/lh;->a:Lq3/rh;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq3/lh;->a:Lq3/rh;

    invoke-virtual {v0}, Lq3/rh;->b()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
