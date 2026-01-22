.class public final synthetic La3/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:La3/g;


# direct methods
.method public synthetic constructor <init>(La3/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La3/s;->e:La3/g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, La3/s;->e:La3/g;

    invoke-virtual {v0}, La3/g;->p()V

    return-void
.end method
