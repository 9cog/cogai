.class public final synthetic Lp3/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lp3/o0;


# direct methods
.method public synthetic constructor <init>(Lp3/o0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp3/m0;->a:Lp3/o0;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp3/m0;->a:Lp3/o0;

    invoke-virtual {v0}, Lp3/o0;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
