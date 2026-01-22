.class public final synthetic Lr2/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lr2/v;


# direct methods
.method public synthetic constructor <init>(Lr2/v;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/t;->e:Lr2/v;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lr2/t;->e:Lr2/v;

    invoke-static {v0}, Lr2/v;->b(Lr2/v;)V

    return-void
.end method
