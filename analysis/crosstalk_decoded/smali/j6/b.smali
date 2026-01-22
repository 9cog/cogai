.class public final synthetic Lj6/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/speech/tts/TextToSpeech$OnInitListener;


# instance fields
.field public final synthetic a:Lj6/i;


# direct methods
.method public synthetic constructor <init>(Lj6/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj6/b;->a:Lj6/i;

    return-void
.end method


# virtual methods
.method public final onInit(I)V
    .locals 1

    iget-object v0, p0, Lj6/b;->a:Lj6/i;

    invoke-static {v0, p1}, Lj6/i;->e(Lj6/i;I)V

    return-void
.end method
