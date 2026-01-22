.class public final synthetic Lp3/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj5/b;


# instance fields
.field public final synthetic a:Li2/g;


# direct methods
.method public synthetic constructor <init>(Li2/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp3/r0;->a:Li2/g;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lp3/r0;->a:Li2/g;

    const-class v1, [B

    const-string v2, "proto"

    invoke-static {v2}, Li2/b;->b(Ljava/lang/String;)Li2/b;

    move-result-object v2

    sget-object v3, Lp3/p0;->a:Lp3/p0;

    const-string v4, "FIREBASE_ML_SDK"

    invoke-interface {v0, v4, v1, v2, v3}, Li2/g;->a(Ljava/lang/String;Ljava/lang/Class;Li2/b;Li2/e;)Li2/f;

    move-result-object v0

    return-object v0
.end method
