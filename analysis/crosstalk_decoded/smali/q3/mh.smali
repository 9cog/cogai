.class public final synthetic Lq3/mh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lx5/n;


# direct methods
.method public synthetic constructor <init>(Lx5/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq3/mh;->a:Lx5/n;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq3/mh;->a:Lx5/n;

    invoke-virtual {v0}, Lx5/n;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
