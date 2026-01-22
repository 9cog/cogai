.class public final synthetic Lh0/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/w0;


# direct methods
.method public synthetic constructor <init>(Lh0/w0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/v0;->e:Lh0/w0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lh0/v0;->e:Lh0/w0;

    invoke-static {v0}, Lh0/w0;->c(Lh0/w0;)V

    return-void
.end method
